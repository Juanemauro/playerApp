// import { Stack } from '@mui/material';
import { List, Datagrid, NumberField, TextField, DeleteButton, EditButton, SearchInput, TextInput, FilterButton, FilterForm } from 'react-admin';

const playerFilters = [
    <SearchInput source="q" alwaysOn />,
    <TextInput label="First Name" source="firstName"/>,
    <TextInput label="Last Name" source="lastName"/>,
    <TextInput label="Jersey Number" source="jerseyNumber" />,
    <TextInput label="Country" source="country" />,
];

const PlayerList = () => (
    <List filters={playerFilters}>
        {/* <ListToolbar /> */}
        <Datagrid rowClick="show">
            <TextField source="firstName" label="First Name" />
            <TextField source="lastName" label="Last Name" />
            <NumberField source="jerseyNumber" label="Jersey Number" />
            <TextField source="country" label="Country" />
            <EditButton label="Editar" />
            <DeleteButton label="Eliminar" />
        </Datagrid>
    </List>
);

export default PlayerList;

