// Tests: basic response assertions + dynamic variables
pm.test('Status is 200', function () { pm.response.to.have.status(200); });
try {
  var json = pm.response.json();
  if (json.id) pm.environment.set('lastId', json.id);
} catch(e) {}
