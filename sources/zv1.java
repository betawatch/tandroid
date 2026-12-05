// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zv1 implements hvb, ca7 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final /* synthetic */ bw1 G;
    public SparseIntArray e;
    public i14 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public Bitmap j;
    public Bitmap k;
    public Canvas m;
    public BitmapShader n;
    public BitmapShader o;
    public boolean p;
    public AnimatorSet r;
    public boolean s;
    public d87 t;
    public d87 u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final Matrix c = new Matrix();
    public SparseIntArray d = new SparseIntArray();
    public final Paint l = new Paint();
    public final Rect E = new Rect();
    public final Rect F = new Rect();
    public boolean q = lvb.I.o();

    public zv1(bw1 bw1Var) {
        int i;
        int i2;
        owb owbVar;
        this.G = bw1Var;
        if (p(false)) {
            i = ((e) bw1Var).currentAccount;
            qg2 e = qg2.e(i);
            long j = bw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            owb owbVar2 = (owb) longSparseArray.get(j);
            if (owbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        owbVar = new owb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        owbVar = new owb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        owbVar = new owb(string, null);
                    }
                    owbVar2 = owbVar;
                    longSparseArray.put(j, owbVar2);
                }
                owbVar2 = null;
                longSparseArray.put(j, owbVar2);
            }
            this.f = e.g(owbVar2);
            i2 = ((e) bw1Var).currentAccount;
            TLRPC.WallPaper c = qg2.e(i2).c(bw1Var.l6);
            this.g = c;
            i14 i14Var = this.f;
            if (i14Var != null || c != null) {
                r(i14Var, c, false);
                pl.e3(new sc((byte) 18));
            }
        }
        s();
        if (ThemeEditorView.p == null) {
            lvb.r1(true, true);
            return;
        }
        pl.e3(new sc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return lvb.w0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? lvb.w0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // hvb
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? lvb.I.o() : this.q;
    }

    @Override // hvb
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h == null || (bitmap = this.j) == null || (bitmapShader = this.n) == null) {
            lvb.q(f, f2, i, i2);
            return;
        }
        boolean z = this.p;
        Matrix matrix = this.c;
        if (z) {
            lvb.r(this.k, this.o, matrix, i, i2, f, f2);
        } else {
            lvb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
        }
    }

    @Override // hvb
    public final ColorFilter d() {
        return lvb.v3;
    }

    @Override // hvb
    public final Paint e(String str) {
        if (this.f == null && this.h == null && !this.s) {
            return null;
        }
        return (Paint) this.b.get(str);
    }

    @Override // hvb
    public final boolean f() {
        return this.G.T7();
    }

    @Override // hvb
    public final int g(int i) {
        return i(i);
    }

    @Override // hvb
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // hvb
    public final boolean h() {
        return (this.h != null || this.s) ? this.n != null : lvb.b1();
    }

    @Override // hvb
    public final int i(int i) {
        int indexOfKey;
        Integer y0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.s && (y0 = lvb.y0(i, this)) != null) {
            return y0.intValue();
        }
        if (this.f == null) {
            return lvb.w0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = lvb.im.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? lvb.w0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // hvb
    public final void j(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // hvb
    public final int k(int i) {
        return a(i, false);
    }

    public final Drawable l() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : lvb.s0();
    }

    public final void m() {
        Drawable d87Var;
        for (Map.Entry entry : lvb.dm.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    d87Var = new d87(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    d87Var = new d87(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    d87Var = new d87(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    d87Var = new d87(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    d87Var = new d87(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    d87Var = new d87(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    d87Var = new d87(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    d87Var = new d87(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    d87Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (d87Var != null) {
                        int intValue = ((Integer) lvb.em.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            lvb.A1(i(intValue), d87Var);
                            break;
                        }
                    }
                    break;
            }
            if (d87Var != null) {
                this.a.put((String) entry.getKey(), d87Var);
            }
        }
    }

    public final void n() {
        Paint paint;
        for (Map.Entry entry : lvb.fm.entrySet()) {
            Paint paint2 = (Paint) entry.getValue();
            if (paint2 instanceof TextPaint) {
                paint = new TextPaint();
                paint.setTextSize(paint2.getTextSize());
                paint.setTypeface(paint2.getTypeface());
            } else {
                paint = new Paint();
            }
            if ((paint2.getFlags() & 1) != 0) {
                paint.setFlags(1);
            }
            int intValue = ((Integer) lvb.gm.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !"paintChatActionBackgroundDarken".equals(entry.getKey())) {
                paint.setColor(i(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0307  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(Drawable drawable) {
        float f;
        boolean z;
        float f2;
        Paint e;
        Paint e2;
        int width;
        int i;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        Drawable drawable2 = drawable;
        bw1 bw1Var = this.G;
        if (bw1Var.Ba != null) {
            return;
        }
        int i2 = pl.q(drawable2)[0];
        int a = a(lvb.cd, false);
        int i3 = lvb.yd;
        int a2 = a(i3, false);
        if (a != 0 && this.g == null) {
            i2 = a;
        }
        boolean T7 = bw1Var.T7();
        if (T7) {
            i2 = mo2.k(a(lvb.Ea, false), a(lvb.ua, false));
        }
        this.B = i2;
        if (drawable2 instanceof u92) {
            u92 u92Var = (u92) drawable2;
            f = u92Var.f == null ? u92Var.d : 0.0f;
            drawable2 = u92Var.c(false);
        } else {
            f = 0.0f;
        }
        boolean z2 = !T7 && ((drawable2 instanceof yl7) || (drawable2 instanceof BitmapDrawable)) && tla.o() != 0;
        this.C = z2;
        i14 i14Var = this.f;
        if (i14Var != null) {
            TLRPC.ChatTheme chatTheme = i14Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    if (tL_starGiftUnique != null && this.q) {
                        z = true;
                        this.D = z2;
                        if (z2) {
                            boolean z3 = drawable2 instanceof BitmapDrawable;
                            Rect rect = this.F;
                            f2 = 0.0f;
                            Rect rect2 = this.E;
                            if (z3) {
                                Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
                                if (bitmap.getWidth() > bitmap.getHeight()) {
                                    i = (int) (bitmap.getHeight() * (40.0f / bitmap.getWidth()));
                                    width = 40;
                                } else {
                                    width = (int) (bitmap.getWidth() * (40.0f / bitmap.getHeight()));
                                    i = 40;
                                }
                                this.j = Bitmap.createBitmap(width, i, Bitmap.Config.ARGB_8888);
                                this.m = new Canvas(this.j);
                                rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                                rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                                this.m.drawBitmap(bitmap, rect2, rect, (Paint) null);
                                Utilities.blurBitmap(this.j, 3);
                                this.m.drawColor(mo2.o(-16777216, (int) (f * 255.0f)));
                                Bitmap bitmap2 = this.j;
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                this.n = new BitmapShader(bitmap2, tileMode, tileMode);
                                this.k = Bitmap.createBitmap(this.j);
                                this.o = new BitmapShader(this.k, tileMode, tileMode);
                                if (Build.VERSION.SDK_INT >= 33) {
                                    this.n.setFilterMode(2);
                                    this.o.setFilterMode(2);
                                }
                                this.p = true;
                            } else {
                                this.j = Bitmap.createBitmap(60, 80, Bitmap.Config.ARGB_8888);
                                Bitmap bitmap3 = ((yl7) drawable2).h;
                                this.k = bitmap3;
                                if (z) {
                                    this.k = Bitmap.createBitmap(bitmap3);
                                    new Canvas(this.k).drawColor(-870178270);
                                }
                                this.m = new Canvas(this.j);
                                rect2.set(0, 0, this.k.getWidth(), this.k.getHeight());
                                rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                                this.m.drawBitmap(this.k, rect2, rect, (Paint) null);
                                this.m.drawColor(mo2.o(-16777216, (int) (f * 255.0f)));
                                if (z) {
                                    this.m.drawColor(-870178270);
                                }
                                Bitmap bitmap4 = this.j;
                                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                                this.n = new BitmapShader(bitmap4, tileMode2, tileMode2);
                                this.o = new BitmapShader(this.k, tileMode2, tileMode2);
                                if (Build.VERSION.SDK_INT >= 33) {
                                    this.n.setFilterMode(2);
                                    this.o.setFilterMode(2);
                                }
                                this.p = true;
                            }
                        } else {
                            f2 = 0.0f;
                            this.j = null;
                            this.n = null;
                            this.k = null;
                            this.m = null;
                            this.p = false;
                        }
                        e = e("paintChatActionBackground");
                        Paint e3 = e("paintChatActionBackgroundSelected");
                        e2 = e("paintChatMessageBackgroundSelected");
                        HashMap hashMap = this.b;
                        if (e != null) {
                            Paint paint = (Paint) hashMap.get("paintChatActionBackgroundDarken");
                            if (paint == null) {
                                paint = new Paint(1);
                                hashMap.put("paintChatActionBackgroundDarken", paint);
                                paint.setColor(0);
                            }
                            if (this.C) {
                                ColorMatrix colorMatrix = new ColorMatrix();
                                if (drawable2 instanceof yl7) {
                                    if (((yl7) drawable2).s >= f2) {
                                        colorMatrix.setSaturation(1.6f);
                                        pl.n2(colorMatrix, this.q ? 0.97f : 0.92f);
                                        pl.h(colorMatrix, this.q ? 0.12f : -0.06f);
                                    } else {
                                        colorMatrix.setSaturation(1.1f);
                                        pl.n2(colorMatrix, this.q ? 0.4f : 0.8f);
                                        pl.h(colorMatrix, this.q ? 0.08f : -0.06f);
                                    }
                                } else {
                                    colorMatrix.setSaturation(1.6f);
                                    pl.n2(colorMatrix, this.q ? 0.9f : 0.84f);
                                    pl.h(colorMatrix, this.q ? 0.04f : 0.06f);
                                }
                                e.setAlpha(rt7.d4);
                                e.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                                e.setShader(this.o);
                                e.setFilterBitmap(true);
                                e3.setAlpha(rt7.d4);
                                ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                                pl.i(colorMatrix2, 0.26f);
                                pl.n2(colorMatrix2, 0.92f);
                                e3.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
                                e3.setShader(this.o);
                                e3.setFilterBitmap(true);
                                paint.setAlpha(0);
                            } else {
                                e.setColorFilter(null);
                                e.setShader(null);
                                e3.setColorFilter(null);
                                e3.setShader(null);
                                paint.setAlpha(21);
                            }
                        }
                        if (e2 == null) {
                            e2 = new Paint(1);
                            hashMap.put("paintChatMessageBackgroundSelected", e2);
                        }
                        if (!this.D) {
                            if (a2 == 0) {
                                a2 = i(i3);
                            }
                            e2.setColor(a2);
                            e2.setColorFilter(null);
                            e2.setShader(null);
                            return;
                        }
                        ColorMatrix colorMatrix3 = new ColorMatrix();
                        pl.i(colorMatrix3, 2.5f);
                        pl.n2(colorMatrix3, 0.75f);
                        e2.setAlpha(64);
                        e2.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                        e2.setShader(this.o);
                        e2.setFilterBitmap(true);
                        return;
                    }
                }
            }
            tL_starGiftUnique = null;
            if (tL_starGiftUnique != null) {
                z = true;
                this.D = z2;
                if (z2) {
                }
                e = e("paintChatActionBackground");
                Paint e32 = e("paintChatActionBackgroundSelected");
                e2 = e("paintChatMessageBackgroundSelected");
                HashMap hashMap2 = this.b;
                if (e != null) {
                }
                if (e2 == null) {
                }
                if (!this.D) {
                }
            }
        }
        z = false;
        this.D = z2;
        if (z2) {
        }
        e = e("paintChatActionBackground");
        Paint e322 = e("paintChatActionBackgroundSelected");
        e2 = e("paintChatMessageBackgroundSelected");
        HashMap hashMap22 = this.b;
        if (e != null) {
        }
        if (e2 == null) {
        }
        if (!this.D) {
        }
    }

    public final boolean p(boolean z) {
        TLRPC.User user;
        bw1 bw1Var = this.G;
        if (bw1Var.h != null) {
            return false;
        }
        if (z) {
            return (bw1Var.e != null || (user = bw1Var.f) == null || user.bot) ? false : true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        if (r8 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0074, code lost:
    
        if (android.text.TextUtils.equals(qg2.h(r15), qg2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(i14 i14Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        zo5 zo5Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        zo5 zo5Var2;
        boolean equals;
        bw1 bw1Var = this.G;
        zo5Var = ((e) bw1Var).parentLayout;
        if (zo5Var == null || bw1Var.Ba != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.q;
        owb owbVar = i14Var != null ? i14Var.c : null;
        i14 i14Var2 = this.f;
        owb owbVar2 = i14Var2 != null ? i14Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!p(false)) {
                return;
            }
            if (owb.a(owbVar2, owbVar) && this.q == booleanValue) {
                vq3 vq3Var = qg2.s;
                if (wallPaper != null) {
                    if (wallPaper2 != null) {
                        String str = wallPaper.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(wallPaper2.uploadingImage, str);
                        } else if (wallPaper.id == wallPaper2.id) {
                            if (TextUtils.equals(u92.e(wallPaper.settings), u92.e(wallPaper2.settings))) {
                            }
                        }
                    }
                    equals = false;
                }
                if (equals) {
                    return;
                }
            }
        }
        this.q = booleanValue;
        kvb B0 = booleanValue ? lvb.J : lvb.B0();
        yo5 yo5Var = new yo5(B0, B0.Z, B0.o(), !z);
        i14 i14Var3 = this.f;
        if (i14Var3 == null && this.g == null) {
            Drawable s0 = lvb.s0();
            this.C = s0 instanceof yl7;
            o(s0);
            this.v = this.C ? -1 : lvb.w0(null, lvb.Zc, false);
            this.w = this.C ? -1 : lvb.w0(null, lvb.ad, false);
            this.x = this.C ? -1 : lvb.w0(null, lvb.ad, false);
            this.y = this.C ? -1 : lvb.w0(null, lvb.bd, false);
        } else {
            if (this.C) {
                Drawable drawable = this.h;
                if (drawable instanceof yl7) {
                    Bitmap bitmap = ((yl7) drawable).h;
                    this.A = bitmap;
                    if (i14Var3 != null) {
                        TLRPC.ChatTheme chatTheme = i14Var3.d;
                        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                            TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                if (tL_starGiftUnique != null && this.q) {
                                    this.A = Bitmap.createBitmap(bitmap);
                                    new Canvas(this.A).drawColor(-870178270);
                                }
                            }
                        }
                        tL_starGiftUnique = null;
                        if (tL_starGiftUnique != null) {
                            this.A = Bitmap.createBitmap(bitmap);
                            new Canvas(this.A).drawColor(-870178270);
                        }
                    }
                }
            }
            Drawable drawable2 = this.h;
            if (drawable2 != null) {
                o(drawable2);
            }
        }
        this.z = this.B;
        this.v = this.C ? -1 : a(lvb.Zc, true);
        this.w = this.C ? -1 : a(lvb.ad, true);
        this.x = this.C ? -1 : a(lvb.ad, true);
        this.y = this.C ? -1 : a(lvb.bd, true);
        if (i14Var != null || wallPaper != null) {
            int i = pl.q(this.h)[0];
            m();
            n();
        }
        yo5Var.f = false;
        if (bw1Var.l6 < 0) {
            yo5Var.g = false;
        }
        yo5Var.h = new tg((Object) this, (Object) i14Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            yo5Var.k = new wv1(this);
            yo5Var.i = new tv1(this, b2);
            yo5Var.j = new tv1(this, b);
        } else {
            if (bw1Var.m1 != null) {
                bw1Var.Lc();
            }
            yo5Var.h.run();
        }
        yo5Var.e = true;
        yo5Var.m = this;
        yo5Var.l = (short) 250;
        zo5Var2 = ((e) bw1Var).parentLayout;
        ((ActionBarLayout) zo5Var2).e(yo5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(i14 i14Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        ArrayList arrayList;
        jvb jvbVar;
        SparseIntArray R0;
        int indexOfKey2;
        kvb kvbVar;
        boolean z2;
        Drawable drawable;
        int i3;
        char c;
        kvb O0;
        int i4;
        kvb O02;
        i14 i14Var2 = i14Var;
        bw1 bw1Var = this.G;
        if (bw1Var.Ba != null) {
            return;
        }
        this.f = i14Var2;
        this.g = wallPaper;
        Drawable backgroundImage = bw1Var.fragmentView != null ? bw1Var.m1.getBackgroundImage() : null;
        yl7 yl7Var = backgroundImage instanceof yl7 ? (yl7) backgroundImage : null;
        int i5 = yl7Var != null ? yl7Var.g : 0;
        if ((i14Var2 == null || i14Var2.a) && wallPaper == null && (indexOfKey = lvb.lm.indexOfKey(lvb.cd)) >= 0) {
            lvb.lm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (i14Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = lvb.s0();
            if (s0 instanceof yl7) {
                ((yl7) s0).w(i5);
            }
            this.h = null;
            if (lvb.I.o() == this.q) {
                O02 = lvb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (lvb.O0(string) != null && !lvb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (lvb.O0(string2) != null && lvb.O0(string2).o()) {
                    str = string2;
                }
                O02 = this.q ? lvb.O0(str) : lvb.O0(str2);
            }
            lvb.t(O02, false, this.q);
            o(this.h);
            this.s = false;
            s();
            return;
        }
        this.s = false;
        if (a.b != null) {
            lvb.J(a.b, false);
        }
        if (i14Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            i = ((e) this.G).currentAccount;
            boolean z3 = this.q;
            ArrayList arrayList2 = i14Var2.f;
            kvb i6 = i14Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((h14) i14Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                h14 h14Var = (h14) ((kp5) i14Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = h14Var.b(i7);
                TLRPC.TL_theme tL_theme = ((h14) i14Var2.f.get(z3 ? 1 : 0)).b;
                kvb kvbVar2 = new kvb(lvb.O0(lvb.q0(b)));
                arrayList = arrayList2;
                jvbVar = kvbVar2.c(h14Var.a(), b, tL_theme, i, true);
                kvbVar2.u(jvbVar.a);
                i6 = kvbVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                jvbVar = sparseArray != null ? (jvb) sparseArray.get(((h14) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                R0 = lvb.R0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                R0 = str3 != null ? lvb.R0(null, str3, strArr) : new SparseIntArray();
            }
            ((h14) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (jvbVar != null) {
                SparseIntArray clone = R0.clone();
                jvbVar.d(R0, clone);
                owb owbVar = i14Var2.c;
                if (owbVar != null && !TextUtils.isEmpty(owbVar.b) && (kvbVar = jvbVar.b) != null && kvbVar.b == null && !kvbVar.o()) {
                    jvb.g(clone);
                }
                R0 = clone;
            }
            SparseIntArray sparseIntArray = lvb.im;
            for (int i8 = i2; i8 < sparseIntArray.size(); i8++) {
                int keyAt = sparseIntArray.keyAt(i8);
                int valueAt = sparseIntArray.valueAt(i8);
                if (R0.indexOfKey(keyAt) < 0 && (indexOfKey2 = R0.indexOfKey(valueAt)) >= 0) {
                    R0.put(keyAt, R0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = lvb.hm;
            for (int i9 = i2; i9 < iArr.length; i9++) {
                if (R0.indexOfKey(i9) < 0) {
                    R0.put(i9, iArr[i9]);
                }
            }
            this.d = R0;
        }
        if (!TextUtils.isEmpty(qg2.h(this.g))) {
            Drawable drawable2 = this.h;
            i4 = ((e) this.G).currentAccount;
            this.h = dt8.e(drawable2, i4, this.g, this.q);
        } else if (wallPaper != null) {
            this.h = u92.d(this.h, wallPaper, this.q);
        } else {
            if (i14Var2.a) {
                kvb d = i14.d(this.q);
                i3 = ((e) this.G).currentAccount;
                lvb.I(d, i14Var2.g(i3, this.q ? 1 : 0), ((h14) i14Var2.f.get(this.q ? 1 : 0)).g, i5, i2);
                drawable = new ColorDrawable(-16777216);
            } else {
                int i10 = i(lvb.Ee);
                int i11 = i(lvb.Fe);
                int i12 = i(lvb.Ge);
                int i13 = i(lvb.He);
                yl7 yl7Var2 = new yl7();
                yl7Var2.u(i14Var2.j(this.q ? 1 : 0).settings.intensity, yl7Var2.t);
                TLRPC.Document e = i14Var2.e();
                if (yl7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    yl7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    yl7Var2.L.p0(yl7Var2.M);
                    if (yl7Var2.N) {
                        yl7Var2.L.I();
                    }
                }
                yl7Var2.L.d0(lr5.b(e), "80_80", null, null, null, 0);
                yl7Var2.L.N(1);
                yl7Var2.L.M(1);
                yl7Var2.h();
                yl7Var2.p(true, i10, i11, i12, i13);
                yl7Var2.w(i5);
                int e2 = yl7Var2.e();
                boolean z4 = this.q;
                g11 g11Var = new g11((Object) this, (Object) yl7Var2, (byte) 19);
                h14 h14Var2 = (h14) i14Var2.f.get(z4 ? 1 : 0);
                if (h14Var2 == null || h14Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long h = i14Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = h14Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList3 = starGift.attributes;
                    if (arrayList3 != null && document == null) {
                        int size = arrayList3.size();
                        z2 = z4 ? 1 : 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList3.get(i14);
                            int i15 = i14 + 1;
                            int i16 = size;
                            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                                document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                                break;
                            } else {
                                size = i16;
                                i14 = i15;
                            }
                        }
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    TLRPC.Document document2 = document;
                    lr5 b2 = lr5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new h12((Object) g11Var, h, (byte) 4);
                    kr5.z().J(imageReceiver2, null);
                }
                i14Var2 = i14Var;
                i14Var2.n(this.q ? 1 : 0, new vv1(this, i14Var2, z2, yl7Var2, e2));
                drawable = yl7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (yl7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new uv1(yl7Var, (byte) 0));
                ofFloat.addListener(new xv1(yl7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof yl7) {
                yl7 yl7Var3 = (yl7) drawable3;
                yl7Var3.t(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new uv1(yl7Var3, (byte) 1));
                ofFloat2.addListener(new yv1(yl7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (i14Var2 != null || this.G.l6 < 0) {
            c = 0;
        } else {
            if (lvb.I.o() == this.q) {
                O0 = lvb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (lvb.O0(string3) != null && !lvb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (lvb.O0(string4) != null && lvb.O0(string4).o()) {
                    str = string4;
                }
                O0 = this.q ? lvb.O0(str) : lvb.O0(str2);
            }
            c = 0;
            lvb.t(O0, false, this.q);
        }
        int i17 = pl.q(this.h)[c];
        m();
        n();
        o(this.h);
        t(1.0f);
    }

    public final void s() {
        bw1 bw1Var = this.G;
        if (bw1Var.Ba == null && this.f == null && this.g == null) {
            boolean z = bw1Var.T7() && !tla.C0;
            if (z || this.s) {
                this.s = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        lvb.J(a.b, false);
                    }
                    m();
                    n();
                }
                o(lvb.s0());
                t(1.0f);
            }
        }
    }

    public final void t(float f) {
        int a;
        int a2;
        int a3;
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this.b.isEmpty()) {
            return;
        }
        Paint e = e("paintChatActionBackground");
        Paint e2 = e("paintChatActionBackgroundSelected");
        Paint e3 = e("paintChatMessageBackgroundSelected");
        int i = this.B;
        boolean T7 = this.G.T7();
        int i2 = -1;
        if (this.C) {
            a = -1;
        } else {
            a = a(T7 ? lvb.Fa : lvb.Zc, true);
        }
        if (this.C) {
            a2 = -1;
        } else {
            a2 = a(T7 ? lvb.Fa : lvb.ad, true);
        }
        if (this.C) {
            a3 = -1;
        } else {
            a3 = a(T7 ? lvb.Ha : lvb.ad, true);
        }
        if (!this.C) {
            i2 = a(T7 ? lvb.Ga : lvb.bd, true);
        }
        if (f != 1.0f) {
            i = mo2.f(f, this.z, i);
            a = mo2.f(f, this.v, a);
            a2 = mo2.f(f, this.w, a2);
            a3 = mo2.f(f, this.x, a3);
            i2 = mo2.f(f, this.y, i2);
        }
        if (e != null && !this.C) {
            e.setColor(i);
            e2.setColor(i);
        }
        Paint e4 = e("paintChatActionText");
        if (e4 != null) {
            ((TextPaint) e4).linkColor = a2;
            e("paintChatActionText").setColor(a);
            e("paintChatBotButton").setColor(a3);
        }
        lvb.A1(a, getDrawable("drawableMsgStickerCheck"));
        lvb.A1(a, getDrawable("drawableMsgStickerClock"));
        lvb.A1(a, getDrawable("drawableMsgStickerHalfCheck"));
        lvb.A1(a, getDrawable("drawableMsgStickerPinned"));
        lvb.A1(a, getDrawable("drawableMsgStickerReplies"));
        lvb.A1(a, getDrawable("drawableMsgStickerViews"));
        lvb.A1(i2, getDrawable("drawableBotInline"));
        lvb.A1(i2, getDrawable("drawableBotLink"));
        lvb.A1(i2, getDrawable("drawableBotLock"));
        lvb.A1(i2, getDrawable("drawable_botInvite"));
        lvb.A1(i2, getDrawable("drawableCommentSticker"));
        lvb.A1(i2, getDrawable("drawableGoIcon"));
        lvb.A1(i2, getDrawable("drawableReplyIcon"));
        lvb.A1(i2, getDrawable("drawableShareIcon"));
        if (this.m == null || (bitmap = this.k) == null) {
            return;
        }
        Rect rect = this.F;
        Rect rect2 = this.E;
        if (f == 1.0f || (bitmap2 = this.A) == null) {
            this.p = true;
            rect2.set(0, 0, bitmap.getWidth(), this.k.getHeight());
            rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
            this.m.drawBitmap(this.k, rect2, rect, (Paint) null);
            if (e != null) {
                e.setShader(this.o);
                e2.setShader(this.o);
            }
            if (e3 != null) {
                e3.setShader(this.o);
                return;
            }
            return;
        }
        this.p = false;
        rect2.set(0, 0, bitmap2.getWidth(), this.A.getHeight());
        rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
        this.m.drawBitmap(this.A, rect2, rect, (Paint) null);
        Paint paint = this.l;
        paint.setAlpha((int) (f * 255.0f));
        rect2.set(0, 0, this.k.getWidth(), this.k.getHeight());
        rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
        this.m.drawBitmap(this.k, rect2, rect, paint);
        if (e != null) {
            e.setShader(this.n);
            e2.setShader(this.n);
        }
        if (e3 != null) {
            e3.setShader(this.n);
        }
    }
}
