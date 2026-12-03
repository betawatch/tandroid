// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class wy6 implements SeekBar.OnSeekBarChangeListener {
    public final fw3 a = new fw3(this, 29);
    public final /* synthetic */ yy6 b;

    public wy6(yy6 yy6Var) {
        this.b = yy6Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            g07 g07Var = (g07) seekBar.getTag();
            short s = yy6.G0;
            g07Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        yy6 yy6Var = this.b;
        if (yy6Var.d0 != null) {
            yy6Var.b0.removeCallbacks(this.a);
        }
        yy6Var.d0 = (g07) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
