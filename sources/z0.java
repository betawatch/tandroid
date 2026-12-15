// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z0 extends FrameLayout implements xxb {
    public final int a;
    public final ayb b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final mf0 h;
    public final TextView n;
    public float r;

    public z0(int i, ayb aybVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = aybVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, j3f.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        mf0 mf0Var = new mf0(context);
        this.h = mf0Var;
        sv7.i(mf0Var);
        linearLayout.addView(mf0Var, j3f.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, j3f.t(-2, -2, 49, 0, 2, 0, 0));
        t9f.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        mf0 mf0Var = this.h;
        mf0Var.setColorFilter(null);
        mf0Var.setImageDrawable(ry3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        byte b = 0;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (glc.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = i2;
        if (l != null) {
            mf0Var.setAnimatedEmojiDrawable(new qm(9, i2, l.longValue()));
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            qy6.d0(i).m0(tL_inputStickerSetShortName, null, false, false, new y0(this, str, b));
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.xi));
        hashSet.add(Integer.valueOf(eyb.c6));
    }

    public final void b(boolean z, float f) {
        if (z || Math.abs(f - this.r) >= 0.01f) {
            this.r = f;
            int i = eyb.A6;
            ayb aybVar = this.b;
            int u0 = eyb.u0(i, aybVar);
            int i2 = eyb.xi;
            int f2 = hp2.f(f, u0, eyb.u0(i2, aybVar));
            int f3 = hp2.f(f, eyb.u0(i, aybVar), eyb.u0(i2, aybVar));
            PorterDuffColorFilter porterDuffColorFilter = !this.f ? new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN) : null;
            mf0 mf0Var = this.h;
            mf0Var.setColorFilter(porterDuffColorFilter);
            mf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            mf0Var.invalidate();
            this.n.setTextColor(f3);
        }
    }

    @Override // xxb
    public final void updateColors() {
        b(true, this.r);
        boolean z = this.d;
        ayb aybVar = this.b;
        int p1 = z ? eyb.p1(0.1f, eyb.u0(eyb.xi, aybVar)) : eyb.u0(eyb.c6, aybVar);
        int i = this.c;
        setBackground(eyb.V(p1, i, i));
    }
}
