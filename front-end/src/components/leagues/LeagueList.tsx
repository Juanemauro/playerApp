import { List, Datagrid, DeleteButton, EditButton, NumberField, TextField, SearchInput, TextInput, NumberInput } from 'react-admin';

const leaguesfilters = [
    <SearchInput source="q" alwaysOn />,
    <TextInput label="Name" source="name"/>,
    <TextInput label="Count" source="country" />,
    <NumberInput label="Foundation Year" source="foundationYear" />,
    <NumberInput label="Team Count" source="teamCount" />,
    <NumberInput label="Category Count" source="categoryCount" />,
];


const LeagueList = () => (
    <List filters={leaguesfilters}>
        <Datagrid rowClick="show">
            <TextField source="name" />
            <TextField source="country" />
            <TextField source="foundationYear" />
            <NumberField source="teamCount" />
            <NumberField source="categoryCount" />
            <EditButton label="Editar" />
            <DeleteButton label="Eliminar" />
        </Datagrid>
    </List>
);

export default LeagueList;