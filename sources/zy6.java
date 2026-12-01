// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zy6 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ az6 a;

    public zy6(az6 az6Var) {
        this.a = az6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            nz6 nz6Var = (nz6) seekBar.getTag();
            sy6 sy6Var = (sy6) this.a.M.get(nz6Var.c);
            if (sy6Var != null) {
                sy6Var.u(i == 0);
            }
            nz6Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        az6 az6Var = this.a;
        if (az6Var.N != null) {
            az6Var.I.removeMessages(2);
        }
        az6Var.N = (nz6) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
