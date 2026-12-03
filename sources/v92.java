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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class v92 extends Drawable {
    public final boolean a;
    public View b;
    public int c = es7.d4;
    public final float d;
    public final vl e;
    public final nl7 f;
    public final TLRPC.WallPaper g;
    public boolean h;
    public boolean i;
    public final ArrayList j;

    public v92(TLRPC.WallPaper wallPaper, boolean z, boolean z2) {
        TLRPC.WallPaperSettings wallPaperSettings;
        String k;
        TLRPC.WallPaperSettings wallPaperSettings2;
        vl vlVar = new vl(this, (byte) 2);
        this.e = vlVar;
        this.j = new ArrayList();
        vlVar.K0 = true;
        boolean z3 = wallPaper.pattern;
        this.g = wallPaper;
        this.a = z;
        if (z && ((wallPaper.document != null || wallPaper.uploadingImage != null) && !z3 && (wallPaperSettings2 = wallPaper.settings) != null)) {
            this.d = wallPaperSettings2.intensity / 100.0f;
        }
        if ((z3 || wallPaper.document == null) && (wallPaperSettings = wallPaper.settings) != null && wallPaperSettings.background_color != 0) {
            nl7 nl7Var = new nl7();
            this.f = nl7Var;
            TLRPC.WallPaperSettings wallPaperSettings3 = wallPaper.settings;
            nl7Var.p(true, wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            if (wallPaper.document != null) {
                i14.o(ygc.t0, wallPaper.id, new uy1((Object) this, (Object) wallPaper, (byte) 7), wallPaper);
                return;
            }
            return;
        }
        Point point = pl.q;
        int min = Math.min(point.x, point.y);
        int max = Math.max(point.x, point.y);
        if (z2) {
            k = "150_150_wallpaper";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / pl.p));
            sb.append("_");
            k = ep9.k(sb, (int) (max / pl.p), "_wallpaper");
        }
        StringBuilder sb2 = new StringBuilder(k + wallPaper.id);
        sb2.append(e(wallPaper.settings));
        String sb3 = sb2.toString();
        Drawable b = b(wallPaper);
        String str = wallPaper.uploadingImage;
        if (str != null) {
            vlVar.d0(er5.g(str), sb3, b, null, wallPaper, 1);
            return;
        }
        TLRPC.Document document = wallPaper.document;
        if (document != null) {
            vlVar.d0(er5.b(document), sb3, b, null, wallPaper, 1);
        } else {
            vlVar.g0(b);
        }
    }

    public static BitmapDrawable a(Drawable drawable) {
        Bitmap createBitmap = Bitmap.createBitmap(20, 20, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, 20, 20);
        drawable.draw(canvas);
        return new BitmapDrawable(createBitmap);
    }

    public static Drawable b(TLRPC.WallPaper wallPaper) {
        BitmapDrawable a;
        Drawable drawable = wallPaper.thumbDrawable;
        if (drawable != null) {
            return drawable;
        }
        if (wallPaper.stripedThumb != null) {
            return new BitmapDrawable(wallPaper.stripedThumb);
        }
        if (wallPaper.pattern && wallPaper.settings == null) {
            return new ColorDrawable(-16777216);
        }
        if (wallPaper.document != null) {
            a = null;
            while (r2 < wallPaper.document.thumbs.size()) {
                if (wallPaper.document.thumbs.get(r2) instanceof TLRPC.TL_photoStrippedSize) {
                    a = new BitmapDrawable(dr5.B("b", wallPaper.document.thumbs.get(r2).bytes));
                }
                r2++;
            }
        } else {
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            if (wallPaperSettings == null || wallPaperSettings.intensity < 0) {
                a = a(new ColorDrawable(-16777216));
            } else if (wallPaperSettings.second_background_color == 0) {
                a = a(new ColorDrawable(mo2.o(wallPaper.settings.background_color, es7.d4)));
            } else {
                int i = wallPaperSettings.third_background_color;
                int i2 = wallPaperSettings.background_color;
                if (i == 0) {
                    a = a(new GradientDrawable(we0.c(wallPaper.settings.rotation), new int[]{mo2.o(i2, es7.d4), mo2.o(wallPaper.settings.second_background_color, es7.d4)}));
                } else {
                    int o = mo2.o(i2, es7.d4);
                    int o2 = mo2.o(wallPaper.settings.second_background_color, es7.d4);
                    int o3 = mo2.o(wallPaper.settings.third_background_color, es7.d4);
                    int i3 = wallPaper.settings.fourth_background_color;
                    int o4 = i3 != 0 ? mo2.o(i3, es7.d4) : 0;
                    nl7 nl7Var = new nl7();
                    nl7Var.p(true, o, o2, o3, o4);
                    a = new BitmapDrawable(nl7Var.h);
                }
            }
        }
        wallPaper.thumbDrawable = a;
        return a;
    }

    public static v92 d(Drawable drawable, TLRPC.WallPaper wallPaper, boolean z) {
        TLRPC.WallPaperSettings wallPaperSettings;
        TLRPC.WallPaperSettings wallPaperSettings2;
        if (drawable instanceof v92) {
            v92 v92Var = (v92) drawable;
            boolean z2 = v92Var.a;
            TLRPC.WallPaper wallPaper2 = v92Var.g;
            String str = wallPaper.uploadingImage;
            if (str == null ? !(wallPaper.id != wallPaper2.id || !TextUtils.equals(e(wallPaper.settings), e(wallPaper2.settings)) || (wallPaper.document != null && !wallPaper.pattern && (wallPaperSettings = wallPaper.settings) != null && wallPaperSettings.intensity > 0 && z2 != z)) : !(!str.equals(wallPaper2.uploadingImage) || ((wallPaperSettings2 = wallPaper.settings) != null && wallPaper2.settings != null && wallPaperSettings2.intensity > 0 && z2 != z))) {
                return v92Var;
            }
        }
        return new v92(wallPaper, z, false);
    }

    public static String e(TLRPC.WallPaperSettings wallPaperSettings) {
        return wallPaperSettings == null ? "" : String.valueOf(Objects.hash(Boolean.valueOf(wallPaperSettings.blur), Boolean.valueOf(wallPaperSettings.motion), Integer.valueOf(wallPaperSettings.intensity), Integer.valueOf(wallPaperSettings.background_color), Integer.valueOf(wallPaperSettings.second_background_color), Integer.valueOf(wallPaperSettings.third_background_color), Integer.valueOf(wallPaperSettings.fourth_background_color)));
    }

    public final Drawable c(boolean z) {
        Drawable drawable;
        nl7 nl7Var = this.f;
        if (nl7Var != null) {
            return nl7Var;
        }
        vl vlVar = this.e;
        if (z && (drawable = vlVar.n0) != null) {
            return drawable;
        }
        Drawable drawable2 = vlVar.b0;
        return drawable2 != null ? drawable2 : vlVar.t() != null ? vlVar.t() : vlVar.n0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        nl7 nl7Var = this.f;
        if (nl7Var != null) {
            nl7Var.setBounds(getBounds());
            nl7Var.x = this.c;
            nl7Var.draw(canvas);
            return;
        }
        vl vlVar = this.e;
        boolean C = vlVar.C();
        float f = this.d;
        boolean z = true;
        if (C && vlVar.i1 == 1.0f) {
            if (!this.h) {
                this.h = true;
                vlVar.p1 = new PorterDuffColorFilter(mo2.o(-16777216, (int) (f * 255.0f)), PorterDuff.Mode.DARKEN);
            }
            z = false;
        }
        vlVar.j0(getBounds());
        vlVar.setAlpha(this.c / 255.0f);
        vlVar.h(canvas, null);
        if (!z || f == 0.0f) {
            return;
        }
        canvas.drawColor(mo2.o(-16777216, (int) (f * 255.0f)));
    }

    public final void f(View view) {
        ArrayList arrayList = this.j;
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
        int size = arrayList.size();
        vl vlVar = this.e;
        if (size > 0 && !this.i) {
            this.i = true;
            vlVar.I();
        } else if (arrayList.size() <= 0 && this.i) {
            this.i = false;
            vlVar.K();
        }
        nl7 nl7Var = this.f;
        if (nl7Var != null) {
            nl7Var.l();
        }
    }

    public final void g(View view) {
        ArrayList arrayList = this.j;
        arrayList.remove(view);
        int size = arrayList.size();
        vl vlVar = this.e;
        if (size > 0 && !this.i) {
            this.i = true;
            vlVar.I();
        } else if (arrayList.size() <= 0 && this.i) {
            this.i = false;
            vlVar.K();
        }
        nl7 nl7Var = this.f;
        if (nl7Var != null) {
            nl7Var.m();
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
