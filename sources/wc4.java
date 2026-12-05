// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wc4 extends TextView implements evb {
    public final boolean a;
    public final /* synthetic */ xc4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc4(xc4 xc4Var, Context context, boolean z) {
        super(context);
        this.b = xc4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(pl.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        setMinWidth(pl.M(72.0f));
        x6f.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // evb
    public final void updateColors() {
        float f;
        hvb hvbVar = this.b.a;
        boolean z = this.a;
        int v0 = lvb.v0(z ? lvb.Fi : lvb.n6, hvbVar);
        int v02 = lvb.v0(z ? lvb.Ji : lvb.n6, hvbVar);
        setTextColor(isEnabled() ? v02 : lvb.p1(0.6f, v02));
        setBackground(lvb.b0(pl.M(15.0f), z ? v0 : lvb.p1(0.1f, v0)));
        int M = pl.M(15.0f);
        if (z) {
            f = 0.18f;
            v0 = v02;
        } else {
            f = 0.25f;
        }
        int p1 = lvb.p1(f, v0);
        setForeground(lvb.i0(M, M, M, M, 0, p1, p1));
        invalidate();
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
