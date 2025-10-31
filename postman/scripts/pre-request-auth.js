// Pre-request: set auth token dynamically
if (!pm.environment.get('token')) {
  // example: fetch token via auth endpoint (pseudo-code)
  // pm.sendRequest({url: pm.environment.get('baseUrl') + '/auth', method: 'POST', body: {...}}, function (err, res) { pm.environment.set('token', res.json().token); });
  pm.environment.set('token', 'DYNAMIC_TOKEN_PLACEHOLDER');
}
