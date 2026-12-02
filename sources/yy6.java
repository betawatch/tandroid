// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class yy6 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ zy6 a;

    public yy6(zy6 zy6Var) {
        this.a = zy6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            mz6 mz6Var = (mz6) seekBar.getTag();
            ry6 ry6Var = (ry6) this.a.M.get(mz6Var.c);
            if (ry6Var != null) {
                ry6Var.u(i == 0);
            }
            mz6Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        zy6 zy6Var = this.a;
        if (zy6Var.N != null) {
            zy6Var.I.removeMessages(2);
        }
        zy6Var.N = (mz6) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
