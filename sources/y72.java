// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y72 extends Drawable {
    public final boolean a;
    public View b;
    public int c = jq7.d4;
    public final float d;
    public final vm e;
    public final gi7 f;
    public final mbd g;
    public boolean h;
    public boolean i;
    public final ArrayList j;

    public y72(mbd mbdVar, boolean z, boolean z2) {
        nbd nbdVar;
        String k;
        nbd nbdVar2;
        vm vmVar = new vm(this, (byte) 2);
        this.e = vmVar;
        this.j = new ArrayList();
        vmVar.N0 = true;
        boolean z3 = mbdVar.pattern;
        this.g = mbdVar;
        this.a = z;
        if (z && ((mbdVar.document != null || mbdVar.uploadingImage != null) && !z3 && (nbdVar2 = mbdVar.settings) != null)) {
            this.d = s3i.a(nbdVar2.intensity / 100.0f, 0.0f, 1.0f);
        }
        if ((z3 || mbdVar.document == null) && (nbdVar = mbdVar.settings) != null && nbdVar.background_color != 0) {
            gi7 gi7Var = new gi7();
            this.f = gi7Var;
            nbd nbdVar3 = mbdVar.settings;
            gi7Var.q(true, nbdVar3.background_color, nbdVar3.second_background_color, nbdVar3.third_background_color, nbdVar3.fourth_background_color);
            if (mbdVar.document != null) {
                oz3.p(yhf.w0, mbdVar.id, mbdVar, new aw1(this, mbdVar, (byte) 8));
                return;
            }
            return;
        }
        Point point = pm.q;
        int min = Math.min(point.x, point.y);
        int max = Math.max(point.x, point.y);
        if (z2) {
            k = "150_150_wallpaper";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / pm.p));
            sb.append("_");
            k = dja.k(sb, (int) (max / pm.p), "_wallpaper");
        }
        StringBuilder sb2 = new StringBuilder(k + mbdVar.id);
        sb2.append(e(mbdVar.settings));
        String sb3 = sb2.toString();
        Drawable b = b(mbdVar);
        String str = mbdVar.uploadingImage;
        if (str != null) {
            vmVar.b0(vo5.g(str), sb3, b, null, mbdVar, 1);
            return;
        }
        dsb dsbVar = mbdVar.document;
        if (dsbVar != null) {
            vmVar.b0(vo5.b(dsbVar), sb3, b, null, mbdVar, 1);
        } else {
            vmVar.e0(b);
        }
    }

    public static BitmapDrawable a(Drawable drawable) {
        Bitmap createBitmap = Bitmap.createBitmap(20, 20, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, 20, 20);
        drawable.draw(canvas);
        return new BitmapDrawable(createBitmap);
    }

    public static Drawable b(mbd mbdVar) {
        BitmapDrawable a;
        Drawable drawable = mbdVar.thumbDrawable;
        if (drawable != null) {
            return drawable;
        }
        if (mbdVar.stripedThumb != null) {
            return new BitmapDrawable(mbdVar.stripedThumb);
        }
        if (mbdVar.pattern && mbdVar.settings == null) {
            return new ColorDrawable(-16777216);
        }
        if (mbdVar.document != null) {
            a = null;
            while (r2 < mbdVar.document.thumbs.size()) {
                if (mbdVar.document.thumbs.get(r2) instanceof znc) {
                    a = new BitmapDrawable(uo5.B("b", mbdVar.document.thumbs.get(r2).bytes));
                }
                r2++;
            }
        } else {
            nbd nbdVar = mbdVar.settings;
            if (nbdVar == null || nbdVar.intensity < 0) {
                a = a(new ColorDrawable(-16777216));
            } else if (nbdVar.second_background_color == 0) {
                a = a(new ColorDrawable(im2.p(mbdVar.settings.background_color, jq7.d4)));
            } else {
                int i = nbdVar.third_background_color;
                int i2 = nbdVar.background_color;
                if (i == 0) {
                    a = a(new GradientDrawable(pf0.c(mbdVar.settings.rotation), new int[]{im2.p(i2, jq7.d4), im2.p(mbdVar.settings.second_background_color, jq7.d4)}));
                } else {
                    int p = im2.p(i2, jq7.d4);
                    int p2 = im2.p(mbdVar.settings.second_background_color, jq7.d4);
                    int p3 = im2.p(mbdVar.settings.third_background_color, jq7.d4);
                    int i3 = mbdVar.settings.fourth_background_color;
                    int p4 = i3 != 0 ? im2.p(i3, jq7.d4) : 0;
                    gi7 gi7Var = new gi7();
                    gi7Var.q(true, p, p2, p3, p4);
                    a = new BitmapDrawable(gi7Var.h);
                }
            }
        }
        mbdVar.thumbDrawable = a;
        return a;
    }

    public static y72 d(Drawable drawable, mbd mbdVar, boolean z) {
        nbd nbdVar;
        nbd nbdVar2;
        if (drawable instanceof y72) {
            y72 y72Var = (y72) drawable;
            boolean z2 = y72Var.a;
            mbd mbdVar2 = y72Var.g;
            String str = mbdVar.uploadingImage;
            if (str == null ? !(mbdVar.id != mbdVar2.id || !TextUtils.equals(e(mbdVar.settings), e(mbdVar2.settings)) || (mbdVar.document != null && !mbdVar.pattern && (nbdVar = mbdVar.settings) != null && nbdVar.intensity > 0 && z2 != z)) : !(!str.equals(mbdVar2.uploadingImage) || ((nbdVar2 = mbdVar.settings) != null && mbdVar2.settings != null && nbdVar2.intensity > 0 && z2 != z))) {
                return y72Var;
            }
        }
        return new y72(mbdVar, z, false);
    }

    public static String e(nbd nbdVar) {
        return nbdVar == null ? "" : String.valueOf(Objects.hash(Boolean.valueOf(nbdVar.blur), Boolean.valueOf(nbdVar.motion), Integer.valueOf(nbdVar.intensity), Integer.valueOf(nbdVar.background_color), Integer.valueOf(nbdVar.second_background_color), Integer.valueOf(nbdVar.third_background_color), Integer.valueOf(nbdVar.fourth_background_color)));
    }

    public final Drawable c(boolean z) {
        Drawable drawable;
        gi7 gi7Var = this.f;
        if (gi7Var != null) {
            return gi7Var;
        }
        vm vmVar = this.e;
        if (z && (drawable = vmVar.q0) != null) {
            return drawable;
        }
        Drawable drawable2 = vmVar.e0;
        return drawable2 != null ? drawable2 : vmVar.s() != null ? vmVar.s() : vmVar.q0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        gi7 gi7Var = this.f;
        if (gi7Var != null) {
            gi7Var.setBounds(getBounds());
            gi7Var.x = this.c;
            gi7Var.draw(canvas);
            return;
        }
        vm vmVar = this.e;
        boolean B = vmVar.B();
        float f = this.d;
        boolean z = true;
        if (B && vmVar.l1 == 1.0f) {
            if (!this.h) {
                this.h = true;
                vmVar.r1 = new PorterDuffColorFilter(im2.p(-16777216, (int) (f * 255.0f)), PorterDuff.Mode.DARKEN);
            }
            z = false;
        }
        vmVar.h0(getBounds());
        vmVar.setAlpha(this.c / 255.0f);
        vmVar.g(canvas);
        if (!z || f == 0.0f) {
            return;
        }
        canvas.drawColor(im2.p(-16777216, (int) (f * 255.0f)));
    }

    public final void f(View view) {
        ArrayList arrayList = this.j;
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
        int size = arrayList.size();
        vm vmVar = this.e;
        if (size > 0 && !this.i) {
            this.i = true;
            vmVar.H();
        } else if (arrayList.size() <= 0 && this.i) {
            this.i = false;
            vmVar.J();
        }
        gi7 gi7Var = this.f;
        if (gi7Var != null) {
            gi7Var.m();
        }
    }

    public final void g(View view) {
        ArrayList arrayList = this.j;
        arrayList.remove(view);
        int size = arrayList.size();
        vm vmVar = this.e;
        if (size > 0 && !this.i) {
            this.i = true;
            vmVar.H();
        } else if (arrayList.size() <= 0 && this.i) {
            this.i = false;
            vmVar.J();
        }
        gi7 gi7Var = this.f;
        if (gi7Var != null) {
            gi7Var.n();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.c != i) {
            this.c = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
