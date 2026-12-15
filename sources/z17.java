// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class z17 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ a27 a;

    public z17(a27 a27Var) {
        this.a = a27Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            m27 m27Var = (m27) seekBar.getTag();
            s17 s17Var = (s17) this.a.M.get(m27Var.c);
            if (s17Var != null) {
                s17Var.u(i == 0);
            }
            m27Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        a27 a27Var = this.a;
        if (a27Var.N != null) {
            a27Var.I.removeMessages(2);
        }
        a27Var.N = (m27) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
