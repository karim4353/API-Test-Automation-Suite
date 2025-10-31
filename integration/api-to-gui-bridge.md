
# API to GUI Bridge

This document shows how to trigger GUI automation (Selenium/WebdriverIO) after API tests:
- Use Jenkins pipeline: run Newman + REST Assured; if success, trigger GUI stage.
- Example curl trigger to a Selenium runner or Jenkins job:
  `curl -X POST http://jenkins.example.com/job/gui-tests/build?token=TRIGGER_TOKEN`
- Or use Newman to run smoke collection and then call GUI tests via `exec` step.
