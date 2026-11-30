// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zw6 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ ax6 a;

    public zw6(ax6 ax6Var) {
        this.a = ax6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            nx6 nx6Var = (nx6) seekBar.getTag();
            sw6 sw6Var = (sw6) this.a.M.get(nx6Var.c);
            if (sw6Var != null) {
                sw6Var.u(i == 0);
            }
            nx6Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        ax6 ax6Var = this.a;
        if (ax6Var.N != null) {
            ax6Var.I.removeMessages(2);
        }
        ax6Var.N = (nx6) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
