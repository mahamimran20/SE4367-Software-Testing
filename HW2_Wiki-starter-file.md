# Homework 2 – Facts  
**SE 4367: Software Testing, Verification, Validation, and QA**

---

## 1. Introduction

This assignment is about working with an existing Java web app called Facts, which shows software engineering facts from Robert Glass's book. The goal is to understand the codebase, write unit tests, refactor the code, and add a new feature using TDD. Each week we focus on a different part of that process.

**Summary:**

For week 1 I cloned the repo and got it running on my machine first. Then I spent time reading through the code to figure out how everything connects before writing any tests. The app loads facts from an XML file using a SAX parser and lets users search through them. I focused mostly on FactList.java since thats where the search() method is. Once I understood how it worked I wrote JUnit tests covering different scenarios like finding a match, not finding anything, invalid inputs, and some edge cases. I made sure not to change any existing code before writing the tests.

## 2. JUnit Testing for `search()` Method

### Test Cases Created
List the tests you implemented:

Test 1: search_byAuthor_matchFound – searched for "Einstein" by author, expected to get 1 result back

Test 2: search_byAuthor_noMatchFound – searched for something that doesn't exist, expected 0 results

Test 3: search_byText_matchFound – searched a keyword from the fact text, expected 1 match

Test 4: search_byType_matchFound – searched by the type field, expected the right fact to come back

Test 5: search_allMode_matchesAnyField – used ALL mode to search across every field at once

Test 6: search_caseInsensitive_shouldStillMatch – typed "EINSTEIN" in all caps to see if it still matched (it did because the code uses toLowerCase)

Test 7: search_allMode_returnsMultipleResults – used a common letter to make sure multiple results come back

Invalid Input 1: search_invalidMode_returnsNoResults – passed in -1 as the mode, which is not a valid mode, expected 0 results back

Invalid Input 2: search_nullString_throwsException – passed null as the search string, the method throws a NullPointerException which shows there is no null check

Edge Case 1: search_emptyString_matchesAll – passed in an empty string and it matched everything, which is actually a bug

Edge Case 2: search_emptyList_returnsEmpty – searched on a list with no facts in it to make sure it doesn't crash

### Observability

I checked the output by looking at two things. First I used getSize() on the returned FactList to see how many results came back. Then I used get(0).getAuthor() to check that the right fact was actually returned and not just any random one. Those two things were enough to tell me if the method was working correctly or not.

### Controllability

I had control over three things during testing. The search string was one. I tried things like "Einstein", a fake name, all caps, and an empty string. The mode was another, I tested all four modes (author, text, type, all). And I also controlled what facts were in the list by manually creating Fact objects in the @BeforeEach setup instead of loading from the XML file, so I always knew exactly what data was there.

### Challenges Encountered

The empty string thing was confusing at first. I expected it to return nothing but it actually matched every fact in the list. After looking at it more I realized that's because indexOf("") in Java always returns 0, so the condition never fails. That means the method has no input validation which is a bug. Another thing that tripped me up was that the app normally reads from an XML file at startup, so I couldn't just run search() by itself. I had to manually build the test data in the setup method instead.

## 3. Maintainability Evaluation

### 3.1 My Own Analysis (Completed Before Using AI)

**What Was Difficult to Understand? Why?**
> (Be specific — mention classes/methods.)

**What Was Easy to Modify or Extend?**
> (Explain clearly.)

**What Would I Improve as the Original Developer?**
> (List practical improvements.)

---

### 3.2 AI Comparison (Completed After 3.1)

**Summary of AI Suggestions**
> (What did the AI recommend?)

**What I Agreed With**
> (Explain why.)

**What I Disagreed With**
> (Explain why.)

**One Example Where My Judgment Was Better**
> (Important: show independent thinking.)

---

## 4. Refactoring Decisions

**Changes Made**
- Renamed:
- Broke large methods:
- Removed duplication:
- Other improvements:

**Why These Changes Improve Maintainability**
> (Explain impact.)

**Behavior Verification**
> Confirm all original tests passed after refactoring.

---

## 5. Test-Driven Development – “Add New Fact” Feature

### Feature Definition

**Expected Behavior**
> (Describe what the feature should do.)

**Validation Rules**
- What happens if fields are missing?
- What happens if input is invalid?
- What errors are handled?

---

### TDD Process

**Tests Written First**
List the test names you created before coding:

- Test:
- Test:
- Edge Case:

**Implementation Summary**
> Describe how you implemented the feature after tests failed.

**Verification**
> Confirm all tests passed and no existing functionality broke.

---

## 6. AI Interaction Log

| Prompt | Purpose | Summary of AI Response | Accepted / Modified / Rejected | Why |
|--------|---------|------------------------|--------------------------------|-----|
|        |         |                        |                                |     |
|        |         |                        |                                |     |
|        |         |                        |                                |     |

> Include only meaningful AI interactions (analysis, test ideas, etc.)

---

## 7. Code Coverage Report

**Coverage Achieved**
- Statement Coverage: ___%
- Branch Coverage: ___%
- Method Coverage: ___%

**Screenshots**
Insert PNG screenshots below:
(Add coverage screenshots here)


---

## 8. AI Reflection and Ethics (½–1 Page)

**How Did AI Help You?**
> (Examples.)

**Where Was AI Incorrect or Misleading?**
> (Be honest.)

**Risks of Relying Too Much on AI**
> (Testing, understanding, debugging, etc.)

**How Should AI Be Used Responsibly in Software Development?**
> (Your perspective as an engineer.)

---

## Final Checklist

- [ ] Repository cloned and ran successfully  
- [ ] `search()` tests written before modification  
- [ ] Maintainability analysis completed without AI first  
- [ ] Refactoring completed with no behavior change  
- [ ] TDD followed (tests before feature code)  
- [ ] Feature implemented successfully  
- [ ] Coverage report generated (~80%)  
- [ ] AI interactions documented  
- [ ] Reflection completed  
- [ ] Submitted correct branch and repository link  

---
