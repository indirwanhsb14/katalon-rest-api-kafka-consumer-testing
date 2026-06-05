import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import groovy.json.JsonSlurper

def response = WS.sendRequest(findTestObject('PUT_Update_Post'))

WS.verifyResponseStatusCode(response, 200)

def json = new JsonSlurper().parseText(response.getResponseBodyContent())

assert json.id == 1
assert json.title == "Updated Katalon API Automation Test"
assert json.body == "This post is updated from Katalon Studio"
assert json.userId == 1

println("PUT Update Post successfully validated.")
println("Updated Title: " + json.title)