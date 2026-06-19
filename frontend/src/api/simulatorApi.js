import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api/cpu';

export const executeProgram = async (sourceCode) => {
  try {
    const response = await axios.post(`${API_BASE_URL}/execute`, { sourceCode });
    return response.data;
  } catch (error) {
    console.error("API Execution Error:", error);
    throw error;
  }
};