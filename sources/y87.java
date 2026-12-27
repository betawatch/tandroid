// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class y87 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ z87 a;

    public y87(z87 z87Var) {
        this.a = z87Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            l97 l97Var = (l97) seekBar.getTag();
            r87 r87Var = (r87) this.a.P.get(l97Var.c);
            if (r87Var != null) {
                r87Var.u(i == 0);
            }
            l97Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        z87 z87Var = this.a;
        if (z87Var.Q != null) {
            z87Var.L.removeMessages(2);
        }
        z87Var.Q = (l97) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
