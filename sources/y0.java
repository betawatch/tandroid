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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y0 extends FrameLayout implements xue {
    public final int a;
    public final ave b;
    public int c;
    public boolean d;
    public afb e;
    public boolean f;
    public final vf0 h;
    public final TextView n;
    public float r;

    public y0(int i, ave aveVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = aveVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, f2i.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        vf0 vf0Var = new vf0(context);
        this.h = vf0Var;
        jq7.i(vf0Var);
        linearLayout.addView(vf0Var, f2i.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, f2i.t(-2, -2, 49, 0, 2, 0, 0));
        bai.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        vf0 vf0Var = this.h;
        vf0Var.setColorFilter(null);
        vf0Var.setImageDrawable(lw3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        byte b = 0;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (yhf.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = i2;
        if (l != null) {
            vf0Var.setAnimatedEmojiDrawable(new en(9, i2, l.longValue()));
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            m5c m5cVar = new m5c();
            m5cVar.short_name = "RestrictedEmoji";
            ut6.e0(i).n0(m5cVar, null, false, false, new x0(this, str, b));
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.xi));
        hashSet.add(Integer.valueOf(eve.c6));
    }

    public final void b(boolean z, float f) {
        if (z || Math.abs(f - this.r) >= 0.01f) {
            this.r = f;
            int i = eve.A6;
            ave aveVar = this.b;
            int u0 = eve.u0(i, aveVar);
            int i2 = eve.xi;
            int f2 = im2.f(f, u0, eve.u0(i2, aveVar));
            int f3 = im2.f(f, eve.u0(i, aveVar), eve.u0(i2, aveVar));
            PorterDuffColorFilter porterDuffColorFilter = !this.f ? new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN) : null;
            vf0 vf0Var = this.h;
            vf0Var.setColorFilter(porterDuffColorFilter);
            vf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            vf0Var.invalidate();
            this.n.setTextColor(f3);
        }
    }

    @Override // xue
    public final void updateColors() {
        b(true, this.r);
        boolean z = this.d;
        ave aveVar = this.b;
        int q1 = z ? eve.q1(0.1f, eve.u0(eve.xi, aveVar)) : eve.u0(eve.c6, aveVar);
        int i = this.c;
        setBackground(eve.W(q1, i, i));
    }
}
