// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xw6 implements SeekBar.OnSeekBarChangeListener {
    public final e14 a = new e14(this, 27);
    public final /* synthetic */ zw6 b;

    public xw6(zw6 zw6Var) {
        this.b = zw6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            gy6 gy6Var = (gy6) seekBar.getTag();
            short s = zw6.G0;
            gy6Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        zw6 zw6Var = this.b;
        if (zw6Var.d0 != null) {
            zw6Var.b0.removeCallbacks(this.a);
        }
        zw6Var.d0 = (gy6) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
