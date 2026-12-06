// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x31 extends t21 implements kvb {
    public final nvb a;
    public Runnable b;
    public Runnable c;
    public z31 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public x31(nvb nvbVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = nvbVar;
        int i = svb.vj;
        int j = nvbVar != null ? nvbVar.j(i) : svb.x0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(svb.f0((j & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            gu2.s(textView, 1, 14.0f);
            er8.x(textView, i, nvbVar, null, 2131743482);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (fg6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            gbf.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, n0f.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            qwb.s(imageView, i, nvbVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(svb.f0((j & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            gbf.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, n0f.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new k1(this, (byte) 24));
    }

    @Override // y21
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable == null || this.f) {
            return;
        }
        runnable.run();
    }

    @Override // y21
    public final void d(z31 z31Var) {
        this.d = z31Var;
    }

    public final void e(String str) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void f() {
        if (this.d != null) {
            this.f = true;
            Runnable runnable = this.b;
            if (runnable != null) {
                runnable.run();
            }
            z31 z31Var = this.d;
            if (z31Var != null) {
                z31Var.b();
            }
        }
    }

    @Override // kvb
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = svb.vj;
            nvb nvbVar = this.a;
            int j = ((nvbVar != null ? nvbVar.j(i) : svb.x0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                svb.H1(drawable, j, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                svb.H1(drawable2, j, true);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    public x31(nvb nvbVar, Context context, boolean z) {
        this(nvbVar, context, z, !z);
    }
}
