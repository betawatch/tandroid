// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
