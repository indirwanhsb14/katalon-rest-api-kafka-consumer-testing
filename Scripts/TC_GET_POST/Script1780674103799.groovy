import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import groovy.json.JsonSlurper

def response = WS.sendRequest(findTestObject('GET_Post_By_ID'))

WS.verifyResponseStatusCode(response, 200)

def json = new JsonSlurper().parseText(response.getResponseBodyContent())

assert json.id == 1
assert json.userId != null
assert json.title != null
assert json.body != null

println("GET Post by ID successfully validated.")
println("Post ID: " + json.id)
println("Title: " + json.title)