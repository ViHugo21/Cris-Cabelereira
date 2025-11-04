import React, { useState } from 'react';
import axios from 'axios';

const AgendamentoForm = () => {
  const [formData, setFormData] = useState({
    nome: '',
    telefone: '',
    horario: '',
    servico: ''
  });

  const [mensagem, setMensagem] = useState('');

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await axios.post('http://localhost:8080/agendamentos', formData);
      setMensagem('Agendamento realizado com sucesso!');
      setFormData({ nome: '', telefone: '', horario: '', servico: '' });
    } catch (error) {
      setMensagem('Erro ao agendar. Verifique os dados.');
    }
  };

  return (
    <div>
      <h2>Agendar Horário</h2>
      <form onSubmit={handleSubmit}>
        <input name="nome" placeholder="Nome" value={formData.nome} onChange={handleChange} required />
        <input name="telefone" placeholder="Telefone (ex: (11) 91234-5678)" value={formData.telefone} onChange={handleChange} required />
        <input name="horario" type="datetime-local" value={formData.horario} onChange={handleChange} required />
        <input name="servico" placeholder="Serviço desejado" value={formData.servico} onChange={handleChange} required />
        <button type="submit">Agendar</button>
      </form>
      {mensagem && <p>{mensagem}</p>}
    </div>
  );
};

export default AgendamentoForm;

