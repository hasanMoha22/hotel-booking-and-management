export const DEFAULT_ROOM_TYPES = ['Single', 'Double', 'Deluxe', 'Suite', 'Family'];

export const mergeRoomTypes = (types = []) => [
  ...DEFAULT_ROOM_TYPES,
  ...types.filter((type) => type && !DEFAULT_ROOM_TYPES.includes(type)),
];
