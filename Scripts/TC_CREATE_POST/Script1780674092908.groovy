import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import groovy.json.JsonSlurper

def response = WS.sendRequest(findTestObject('POST_Create_Post'))

WS.verifyResponseStatusCode(response, 201)

def json = new JsonSlurper().parseText(response.getResponseBodyContent())

assert json.title == "Katalon API Automation Test"
assert json.body == "This post is created from Katalon Studio"
assert json.userId == 1
assert json.id != null

println("POST Create Post successfully validated.")
println("Created Post ID: " + json.id)