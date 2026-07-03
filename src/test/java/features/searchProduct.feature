Feature: Search and Place the order for Products

@tag1
Scenario Outline: Search Experience for product search in both home and Offers page

Given User is on GreenCart Landing page
When user searched with Shortname <Name> and extracted actual name of product
Then user searched for <Name> shortname in offers page
And  validate product name in offers page matches with Landing Page

Examples:
| Name  |
| Tom 	|

@tag2
Scenario Outline: Search for product search in both home and Offers page

Given User is on GreenCart Landing page
When user searched with Shortname <Name> and extracted actual name of product
Then user searched for <Name> shortname in offers page
And  validate product name in offers page matches with Landing Page

Examples:
| Name  |
| Tom 	|


@tag3
Scenario Outline: Search for product search

Given User is on GreenCart Landing page
When user searched with Shortname <Name> and extracted actual name of product
Then user searched for <Name> shortname in offers page
And  validate product name in offers page matches with Landing Page

Examples:
| Name  |
| Beet 	|