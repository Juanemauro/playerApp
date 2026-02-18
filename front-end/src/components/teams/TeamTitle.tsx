import { useRecordContext } from 'react-admin';
import { IconButton, Box, Typography } from '@mui/material';
import ArrowBackIcon from '@mui/icons-material/ArrowBack';
import { useNavigate } from 'react-router-dom';

export const TeamTitle = () => {
    const record = useRecordContext();
    const navigate = useNavigate();

    return (
        <Box display="flex" alignItems="center">
            <IconButton
                onClick={() => navigate(-1)}
                size="small"
                sx={{ mr: 1, color: 'inherit' }}
            >
                <ArrowBackIcon />
            </IconButton>
            <Typography variant="h6" component="span">
                {record ? record.name : 'Cargando equipo...'}
            </Typography>
        </Box>
    );
};