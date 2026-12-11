package service;
import view.ICarDrawable;

public interface CarUpdateObserver {
    public void onDrawableUpdated();
    public void onDrawableAdded(ICarDrawable drawable);
    public void onDrawableRemoved(ICarDrawable drawable);
}
