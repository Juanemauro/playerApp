import { List, Datagrid, TextField, NumberField, EditButton, DeleteButton, NumberInput, SearchInput, TextInput } from "react-admin";

const leaguesfilters = [
    <SearchInput source="q" alwaysOn />,
    <TextInput label="Name" source="name"/>,
    <NumberInput label="Foundation Year" source="foundation_year" />,
    <TextInput label="Count" source="country" />

];

const TeamList = () => (
    <List filters={leaguesfilters}>
        <Datagrid rowClick="show">
            <TextField source="name" />
            <NumberField source="foundationYear" label="Founded" />
            <TextField source="country" />
            <EditButton label="Editar" />
            <DeleteButton label="Eliminar" />
        </Datagrid>
    </List>
);

export default TeamList;