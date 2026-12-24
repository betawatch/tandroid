// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class z31 extends v21 implements h0c {
    public final k0c a;
    public Runnable b;
    public Runnable c;
    public b41 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public z31(k0c k0cVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = k0cVar;
        int i = p0c.pj;
        int h = k0cVar != null ? k0cVar.h(i) : p0c.v0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(p0c.d0((h & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            xu2.r(textView, 1, 14.0f);
            vu8.y(textView, i, k0cVar, null, 2131743362);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (wi6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            fhf.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, n6f.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            r1c.s(imageView, i, k0cVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(p0c.d0((h & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            fhf.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, n6f.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new k1(this, (byte) 25));
    }

    @Override // a31
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable == null || this.f) {
            return;
        }
        runnable.run();
    }

    @Override // a31
    public final void d(b41 b41Var) {
        this.d = b41Var;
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
            b41 b41Var = this.d;
            if (b41Var != null) {
                b41Var.b();
            }
        }
    }

    @Override // h0c
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = p0c.pj;
            k0c k0cVar = this.a;
            int h = ((k0cVar != null ? k0cVar.h(i) : p0c.v0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                p0c.F1(drawable, h, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                p0c.F1(drawable2, h, true);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    public z31(k0c k0cVar, Context context, boolean z) {
        this(k0cVar, context, z, !z);
    }
}
