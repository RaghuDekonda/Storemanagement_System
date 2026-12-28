/**
 * actions.js
 * Single source of truth for what each role can do, mirroring
 * employeeSecutiry's authorizeHttpRequests rules exactly:
 *
 *   POST /employees/**                         -> MANAGER
 *   GET  /employees/read/**                     -> PRODUCT-MANAGER, MANAGER
 *   POST /product/desk/**                       -> CASHIER, MANAGER, PRODUCT-MANAGER
 *   POST /product/**  (excluding /desk/**)       -> MANAGER, PRODUCT-MANAGER
 *   GET  /product/desk/**                        -> CASHIER, MANAGER, PRODUCT-MANAGER
 *
 * If the backend's security rules change, update this list to match —
 * this file does not read the rules from the server, it mirrors them.
 */

const ROLES = {
  MANAGER: 'MANAGER',
  PRODUCT_MANAGER: 'PRODUCT-MANAGER',
  CASHIER: 'CASHIER'
};

const ROLE_LABELS = {
  [ROLES.MANAGER]: 'Manager',
  [ROLES.PRODUCT_MANAGER]: 'Product Manager',
  [ROLES.CASHIER]: 'Cashier'
};

const ACTIONS = [
  // ---------------- Employees ----------------
  {
    id: 'employee-add',
    category: 'Employees',
    method: 'POST',
    path: '/employees/add',
    label: 'Add employee',
    desc: 'Create a new employee record.',
    roles: [ROLES.MANAGER],
    body: true,
    bodyPlaceholder: '{\n  "employeeID": "E101",\n  "name": "Jane Doe",\n  "role": "CASHIER"\n}'
  },
  {
    id: 'employee-update',
    category: 'Employees',
    method: 'POST',
    path: '/employees/update/{employeeID}',
    label: 'Update employee',
    desc: 'Update an existing employee by ID.',
    roles: [ROLES.MANAGER],
    params: [{ name: 'employeeID', label: 'Employee ID' }],
    body: true,
    bodyPlaceholder: '{\n  "name": "Jane Doe",\n  "role": "CASHIER"\n}'
  },
  {
    id: 'employee-delete',
    category: 'Employees',
    method: 'POST',
    path: '/employees/delete/{employeeID}',
    label: 'Delete employee',
    desc: 'Remove an employee by ID.',
    roles: [ROLES.MANAGER],
    params: [{ name: 'employeeID', label: 'Employee ID' }]
  },
  {
    id: 'employee-read-all',
    category: 'Employees',
    method: 'GET',
    path: '/employees/read/readAll',
    label: 'List all employees',
    desc: 'Fetch every employee record.',
    roles: [ROLES.MANAGER, ROLES.PRODUCT_MANAGER]
  },
  {
    id: 'employee-by-role',
    category: 'Employees',
    method: 'GET',
    path: '/employees/read/byRole/{role}',
    label: 'Find employees by role',
    desc: 'Look up employees assigned to a given role.',
    roles: [ROLES.MANAGER, ROLES.PRODUCT_MANAGER],
    params: [{ name: 'role', label: 'Role (e.g. CASHIER)' }]
  },
  {
    id: 'employee-by-name',
    category: 'Employees',
    method: 'GET',
    path: '/employees/read/byName/{name}',
    label: 'Find employees by name',
    desc: 'Look up employees by name.',
    roles: [ROLES.MANAGER, ROLES.PRODUCT_MANAGER],
    params: [{ name: 'name', label: 'Name' }]
  },

  // ---------------- Products (management) ----------------
  {
    id: 'product-add',
    category: 'Products',
    method: 'POST',
    path: '/product/add',
    label: 'Add product',
    desc: 'Create a new product in inventory.',
    roles: [ROLES.MANAGER, ROLES.PRODUCT_MANAGER],
    body: true,
    bodyPlaceholder: '{\n  "productName": "Widget",\n  "productQuantity": "50"\n}'
  },
  {
    id: 'product-update',
    category: 'Products',
    method: 'POST',
    path: '/product/update/{productId}',
    label: 'Update product',
    desc: 'Update an existing product by ID.',
    roles: [ROLES.MANAGER, ROLES.PRODUCT_MANAGER],
    params: [{ name: 'productId', label: 'Product ID' }],
    body: true,
    bodyPlaceholder: '{\n  "productName": "Widget",\n  "productQuantity": "75"\n}'
  },
  {
    id: 'product-delete',
    category: 'Products',
    method: 'POST',
    path: '/product/delete/{productId}',
    label: 'Delete product',
    desc: 'Remove a product by ID.',
    roles: [ROLES.MANAGER, ROLES.PRODUCT_MANAGER],
    params: [{ name: 'productId', label: 'Product ID' }]
  },

  // ---------------- Sales desk ----------------
  {
    id: 'product-sell',
    category: 'Sales Desk',
    method: 'POST',
    path: '/product/desk/sell',
    label: 'Sell product',
    desc: 'Record a sale, reducing stock quantity.',
    roles: [ROLES.MANAGER, ROLES.PRODUCT_MANAGER, ROLES.CASHIER],
    body: true,
    bodyPlaceholder: '{\n  "productName": "Widget",\n  "productQuantity": "2"\n}'
  },
  {
    id: 'product-desk-all',
    category: 'Sales Desk',
    method: 'GET',
    path: '/product/desk/all',
    label: 'List all products',
    desc: 'Fetch every product available at the desk.',
    roles: [ROLES.MANAGER, ROLES.PRODUCT_MANAGER, ROLES.CASHIER]
  },
  {
    id: 'product-desk-id',
    category: 'Sales Desk',
    method: 'GET',
    path: '/product/desk/id/{productId}',
    label: 'Find product by ID',
    desc: 'Look up a single product by its ID.',
    roles: [ROLES.MANAGER, ROLES.PRODUCT_MANAGER, ROLES.CASHIER],
    params: [{ name: 'productId', label: 'Product ID' }]
  },
  {
    id: 'product-desk-name',
    category: 'Sales Desk',
    method: 'GET',
    path: '/product/desk/name/{productName}',
    label: 'Find product by name',
    desc: 'Look up a single product by name.',
    roles: [ROLES.MANAGER, ROLES.PRODUCT_MANAGER, ROLES.CASHIER],
    params: [{ name: 'productName', label: 'Product name' }]
  }
];

function actionsForRole(role) {
  return ACTIONS.filter(a => a.roles.includes(role));
}
