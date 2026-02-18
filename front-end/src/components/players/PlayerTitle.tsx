import { useRecordContext } from 'react-admin';
import { IconButton } from '@mui/material';
import ArrowBackIcon from '@mui/icons-material/ArrowBack';
import { useNavigate } from 'react-router-dom';

const PlayerTitle = () => {
    const record = useRecordContext();
    const navigate = useNavigate();

    return (
        <div style={{ display: 'flex', alignItems: 'center' }}>
            <IconButton onClick={() => navigate(-1)} sx={{ mr: 1 }}>
                <ArrowBackIcon />
            </IconButton>
            <span>
                {record ? `${record.firstName} ${record.lastName}` : 'Cargando...'}
            </span>
        </div>
    );
};

export default PlayerTitle;