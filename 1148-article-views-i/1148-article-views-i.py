import pandas as pd

def article_views(views: pd.DataFrame) -> pd.DataFrame:
    return pd.DataFrame(views[views['viewer_id'] == views['author_id']].sort_values(by='author_id')['author_id'].drop_duplicates(keep='first')).rename(columns = {'author_id' : 'id'})