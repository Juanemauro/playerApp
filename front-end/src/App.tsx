
import { Admin, Resource } from 'react-admin';
import { Dashboard } from "./components/Dashboard";
import PlayerList from './components/players/PlayerList';
import dataProvider from './libs/sgx/api/dataprovider';
import PlayerCreate from './components/players/PlayerCreate';
import PlayerEdit from './components/players/PlayerEdit';
import PlayerShow from './components/players/PlayerShow';
import TeamCreate from './components/teams/TeamCreate';
import TeamEdit from './components/teams/TeamEdit';
import TeamList from './components/teams/TeamList';
import TeamShow from './components/teams/TeamShow';
import PersonIcon from '@mui/icons-material/Person';
import GroupIcon from '@mui/icons-material/Group';
import LeagueCreate from './components/leagues/LeagueCreate';
import LeagueEdit from './components/leagues/LeagueEdit';
import LeagueList from './components/leagues/LeagueList';
import LeagueShow from './components/leagues/LeagueShow';
import GroupWorkIcon from '@mui/icons-material/GroupWork'; 
import { Layout } from './Layout';


export const App = () => (
    <Admin dataProvider={dataProvider} dashboard={Dashboard} layout={Layout}>
        <Resource name="players" icon={PersonIcon} list={PlayerList} create={PlayerCreate} show={PlayerShow} edit={PlayerEdit} />
        <Resource
            name="teams"
            icon={GroupIcon}
            list={TeamList}
            create={TeamCreate}
            edit={TeamEdit}
            show={TeamShow}
            recordRepresentation="name"
        />
        <Resource
            name="leagues"
            icon={GroupWorkIcon}
            list={LeagueList}
            create={LeagueCreate}
            edit={LeagueEdit}
            show={LeagueShow}
            recordRepresentation="name"
        />
    </Admin>
);