import { Show, SimpleShowLayout, TextField } from "react-admin";
import PlayerTitle from "./LeagueTitle";

const PlayerShow = () => {
    return (
        <Show title={<PlayerTitle />}>
            <SimpleShowLayout>
                <TextField source="name" />
                <TextField source="country" />
                <TextField source="foundationYear" />
                <TextField source="teamCount" />
                <TextField source="categoryCount" />
            </SimpleShowLayout>
        </Show>
    );
};

export default PlayerShow;