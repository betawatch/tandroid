// default package

import android.widget.SeekBar;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y67 implements SeekBar.OnSeekBarChangeListener {
    public final rz3 a = new rz3(this, 28);
    public final /* synthetic */ a77 b;

    public y67(a77 a77Var) {
        this.b = a77Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            h87 h87Var = (h87) seekBar.getTag();
            short s = a77.J0;
            h87Var.j(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        a77 a77Var = this.b;
        if (a77Var.g0 != null) {
            a77Var.e0.removeCallbacks(this.a);
        }
        a77Var.g0 = (h87) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
