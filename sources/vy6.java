// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vy6 implements SeekBar.OnSeekBarChangeListener {
    public final fw3 a = new fw3(this, 29);
    public final /* synthetic */ xy6 b;

    public vy6(xy6 xy6Var) {
        this.b = xy6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            f07 f07Var = (f07) seekBar.getTag();
            short s = xy6.G0;
            f07Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        xy6 xy6Var = this.b;
        if (xy6Var.d0 != null) {
            xy6Var.b0.removeCallbacks(this.a);
        }
        xy6Var.d0 = (f07) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
