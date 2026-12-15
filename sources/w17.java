// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class w17 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ x17 a;

    public w17(x17 x17Var) {
        this.a = x17Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            j27 j27Var = (j27) seekBar.getTag();
            p17 p17Var = (p17) this.a.M.get(j27Var.c);
            if (p17Var != null) {
                p17Var.u(i == 0);
            }
            j27Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        x17 x17Var = this.a;
        if (x17Var.N != null) {
            x17Var.I.removeMessages(2);
        }
        x17Var.N = (j27) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
