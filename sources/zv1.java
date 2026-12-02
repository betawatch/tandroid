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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class zv1 implements stb, r97 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final /* synthetic */ bw1 G;
    public SparseIntArray e;
    public h14 f;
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
    public s77 t;
    public s77 u;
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
    public boolean q = xtb.I.o();

    public zv1(bw1 bw1Var) {
        int i;
        int i2;
        avb avbVar;
        this.G = bw1Var;
        if (p(false)) {
            i = ((e) bw1Var).currentAccount;
            qg2 e = qg2.e(i);
            long j = bw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            avb avbVar2 = (avb) longSparseArray.get(j);
            if (avbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        avbVar = new avb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        avbVar = new avb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        avbVar = new avb(string, null);
                    }
                    avbVar2 = avbVar;
                    longSparseArray.put(j, avbVar2);
                }
                avbVar2 = null;
                longSparseArray.put(j, avbVar2);
            }
            this.f = e.g(avbVar2);
            i2 = ((e) bw1Var).currentAccount;
            TLRPC.WallPaper c = qg2.e(i2).c(bw1Var.l6);
            this.g = c;
            h14 h14Var = this.f;
            if (h14Var != null || c != null) {
                r(h14Var, c, false);
                ol.d3(new rc((byte) 18));
            }
        }
        s();
        if (ThemeEditorView.p == null) {
            xtb.r1(true, true);
            return;
        }
        ol.d3(new rc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return xtb.w0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? xtb.w0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // stb
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? xtb.I.o() : this.q;
    }

    @Override // stb
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h == null || (bitmap = this.j) == null || (bitmapShader = this.n) == null) {
            xtb.q(f, f2, i, i2);
            return;
        }
        boolean z = this.p;
        Matrix matrix = this.c;
        if (z) {
            xtb.r(this.k, this.o, matrix, i, i2, f, f2);
        } else {
            xtb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
        }
    }

    @Override // stb
    public final ColorFilter d() {
        return xtb.v3;
    }

    @Override // stb
    public final Paint e(String str) {
        if (this.f == null && this.h == null && !this.s) {
            return null;
        }
        return (Paint) this.b.get(str);
    }

    @Override // stb
    public final boolean f() {
        return this.G.T7();
    }

    @Override // stb
    public final int g(int i) {
        return i(i);
    }

    @Override // stb
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // stb
    public final boolean h() {
        return (this.h != null || this.s) ? this.n != null : xtb.b1();
    }

    @Override // stb
    public final int i(int i) {
        int indexOfKey;
        Integer y0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.s && (y0 = xtb.y0(i, this)) != null) {
            return y0.intValue();
        }
        if (this.f == null) {
            return xtb.w0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = xtb.im.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? xtb.w0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // stb
    public final void j(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // stb
    public final int k(int i) {
        return a(i, false);
    }

    public final Drawable l() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : xtb.s0();
    }

    public final void m() {
        Drawable s77Var;
        for (Map.Entry entry : xtb.dm.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    s77Var = new s77(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    s77Var = new s77(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    s77Var = new s77(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    s77Var = new s77(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    s77Var = new s77(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    s77Var = new s77(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    s77Var = new s77(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    s77Var = new s77(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    s77Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (s77Var != null) {
                        int intValue = ((Integer) xtb.em.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            xtb.A1(i(intValue), s77Var);
                            break;
                        }
                    }
                    break;
            }
            if (s77Var != null) {
                this.a.put((String) entry.getKey(), s77Var);
            }
        }
    }

    public final void n() {
        Paint paint;
        for (Map.Entry entry : xtb.fm.entrySet()) {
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
            int intValue = ((Integer) xtb.gm.get((String) entry.getKey())).intValue();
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
        int i2 = ol.q(drawable2)[0];
        int a = a(xtb.cd, false);
        int i3 = xtb.yd;
        int a2 = a(i3, false);
        if (a != 0 && this.g == null) {
            i2 = a;
        }
        boolean T7 = bw1Var.T7();
        if (T7) {
            i2 = lo2.k(a(xtb.Ea, false), a(xtb.ua, false));
        }
        this.B = i2;
        if (drawable2 instanceof u92) {
            u92 u92Var = (u92) drawable2;
            f = u92Var.f == null ? u92Var.d : 0.0f;
            drawable2 = u92Var.c(false);
        } else {
            f = 0.0f;
        }
        boolean z2 = !T7 && ((drawable2 instanceof nl7) || (drawable2 instanceof BitmapDrawable)) && mka.o() != 0;
        this.C = z2;
        h14 h14Var = this.f;
        if (h14Var != null) {
            TLRPC.ChatTheme chatTheme = h14Var.d;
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
                                this.m.drawColor(lo2.o(-16777216, (int) (f * 255.0f)));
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
                                Bitmap bitmap3 = ((nl7) drawable2).h;
                                this.k = bitmap3;
                                if (z) {
                                    this.k = Bitmap.createBitmap(bitmap3);
                                    new Canvas(this.k).drawColor(-870178270);
                                }
                                this.m = new Canvas(this.j);
                                rect2.set(0, 0, this.k.getWidth(), this.k.getHeight());
                                rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                                this.m.drawBitmap(this.k, rect2, rect, (Paint) null);
                                this.m.drawColor(lo2.o(-16777216, (int) (f * 255.0f)));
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
                                if (drawable2 instanceof nl7) {
                                    if (((nl7) drawable2).o >= f2) {
                                        colorMatrix.setSaturation(1.6f);
                                        ol.m2(colorMatrix, this.q ? 0.97f : 0.92f);
                                        ol.h(colorMatrix, this.q ? 0.12f : -0.06f);
                                    } else {
                                        colorMatrix.setSaturation(1.1f);
                                        ol.m2(colorMatrix, this.q ? 0.4f : 0.8f);
                                        ol.h(colorMatrix, this.q ? 0.08f : -0.06f);
                                    }
                                } else {
                                    colorMatrix.setSaturation(1.6f);
                                    ol.m2(colorMatrix, this.q ? 0.9f : 0.84f);
                                    ol.h(colorMatrix, this.q ? 0.04f : 0.06f);
                                }
                                e.setAlpha(es7.d4);
                                e.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                                e.setShader(this.o);
                                e.setFilterBitmap(true);
                                e3.setAlpha(es7.d4);
                                ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                                ol.i(colorMatrix2, 0.26f);
                                ol.m2(colorMatrix2, 0.92f);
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
                        ol.i(colorMatrix3, 2.5f);
                        ol.m2(colorMatrix3, 0.75f);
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
    public final void q(h14 h14Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        ro5 ro5Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        ro5 ro5Var2;
        boolean equals;
        bw1 bw1Var = this.G;
        ro5Var = ((e) bw1Var).parentLayout;
        if (ro5Var == null || bw1Var.Ba != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.q;
        avb avbVar = h14Var != null ? h14Var.c : null;
        h14 h14Var2 = this.f;
        avb avbVar2 = h14Var2 != null ? h14Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!p(false)) {
                return;
            }
            if (avb.a(avbVar2, avbVar) && this.q == booleanValue) {
                uq3 uq3Var = qg2.s;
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
        wtb B0 = booleanValue ? xtb.J : xtb.B0();
        qo5 qo5Var = new qo5(B0, B0.Z, B0.o(), !z);
        h14 h14Var3 = this.f;
        if (h14Var3 == null && this.g == null) {
            Drawable s0 = xtb.s0();
            this.C = s0 instanceof nl7;
            o(s0);
            this.v = this.C ? -1 : xtb.w0(null, xtb.Zc, false);
            this.w = this.C ? -1 : xtb.w0(null, xtb.ad, false);
            this.x = this.C ? -1 : xtb.w0(null, xtb.ad, false);
            this.y = this.C ? -1 : xtb.w0(null, xtb.bd, false);
        } else {
            if (this.C) {
                Drawable drawable = this.h;
                if (drawable instanceof nl7) {
                    Bitmap bitmap = ((nl7) drawable).h;
                    this.A = bitmap;
                    if (h14Var3 != null) {
                        TLRPC.ChatTheme chatTheme = h14Var3.d;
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
        this.v = this.C ? -1 : a(xtb.Zc, true);
        this.w = this.C ? -1 : a(xtb.ad, true);
        this.x = this.C ? -1 : a(xtb.ad, true);
        this.y = this.C ? -1 : a(xtb.bd, true);
        if (h14Var != null || wallPaper != null) {
            int i = ol.q(this.h)[0];
            m();
            n();
        }
        qo5Var.f = false;
        if (bw1Var.l6 < 0) {
            qo5Var.g = false;
        }
        qo5Var.h = new sg((Object) this, (Object) h14Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            qo5Var.k = new wv1(this);
            qo5Var.i = new tv1(this, b2);
            qo5Var.j = new tv1(this, b);
        } else {
            if (bw1Var.m1 != null) {
                bw1Var.Lc();
            }
            qo5Var.h.run();
        }
        qo5Var.e = true;
        qo5Var.m = this;
        qo5Var.l = (short) 250;
        ro5Var2 = ((e) bw1Var).parentLayout;
        ((ActionBarLayout) ro5Var2).e(qo5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(h14 h14Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        ArrayList arrayList;
        vtb vtbVar;
        SparseIntArray R0;
        int indexOfKey2;
        wtb wtbVar;
        boolean z2;
        Drawable drawable;
        int i3;
        char c;
        wtb O0;
        int i4;
        wtb O02;
        h14 h14Var2 = h14Var;
        bw1 bw1Var = this.G;
        if (bw1Var.Ba != null) {
            return;
        }
        this.f = h14Var2;
        this.g = wallPaper;
        Drawable backgroundImage = bw1Var.fragmentView != null ? bw1Var.m1.getBackgroundImage() : null;
        nl7 nl7Var = backgroundImage instanceof nl7 ? (nl7) backgroundImage : null;
        int i5 = nl7Var != null ? nl7Var.g : 0;
        if ((h14Var2 == null || h14Var2.a) && wallPaper == null && (indexOfKey = xtb.lm.indexOfKey(xtb.cd)) >= 0) {
            xtb.lm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (h14Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = xtb.s0();
            if (s0 instanceof nl7) {
                ((nl7) s0).w(i5);
            }
            this.h = null;
            if (xtb.I.o() == this.q) {
                O02 = xtb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (xtb.O0(string) != null && !xtb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (xtb.O0(string2) != null && xtb.O0(string2).o()) {
                    str = string2;
                }
                O02 = this.q ? xtb.O0(str) : xtb.O0(str2);
            }
            xtb.t(O02, false, this.q);
            o(this.h);
            this.s = false;
            s();
            return;
        }
        this.s = false;
        if (a.b != null) {
            xtb.J(a.b, false);
        }
        if (h14Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            i = ((e) this.G).currentAccount;
            boolean z3 = this.q;
            ArrayList arrayList2 = h14Var2.f;
            wtb i6 = h14Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((g14) h14Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                g14 g14Var = (g14) ((cp5) h14Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = g14Var.b(i7);
                TLRPC.TL_theme tL_theme = ((g14) h14Var2.f.get(z3 ? 1 : 0)).b;
                wtb wtbVar2 = new wtb(xtb.O0(xtb.q0(b)));
                arrayList = arrayList2;
                vtbVar = wtbVar2.c(g14Var.a(), b, tL_theme, i, true);
                wtbVar2.u(vtbVar.a);
                i6 = wtbVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                vtbVar = sparseArray != null ? (vtb) sparseArray.get(((g14) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                R0 = xtb.R0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                R0 = str3 != null ? xtb.R0(null, str3, strArr) : new SparseIntArray();
            }
            ((g14) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (vtbVar != null) {
                SparseIntArray clone = R0.clone();
                vtbVar.d(R0, clone);
                avb avbVar = h14Var2.c;
                if (avbVar != null && !TextUtils.isEmpty(avbVar.b) && (wtbVar = vtbVar.b) != null && wtbVar.b == null && !wtbVar.o()) {
                    vtb.g(clone);
                }
                R0 = clone;
            }
            SparseIntArray sparseIntArray = xtb.im;
            for (int i8 = i2; i8 < sparseIntArray.size(); i8++) {
                int keyAt = sparseIntArray.keyAt(i8);
                int valueAt = sparseIntArray.valueAt(i8);
                if (R0.indexOfKey(keyAt) < 0 && (indexOfKey2 = R0.indexOfKey(valueAt)) >= 0) {
                    R0.put(keyAt, R0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = xtb.hm;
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
            this.h = tr8.e(drawable2, i4, this.g, this.q);
        } else if (wallPaper != null) {
            this.h = u92.d(this.h, wallPaper, this.q);
        } else {
            if (h14Var2.a) {
                wtb d = h14.d(this.q);
                i3 = ((e) this.G).currentAccount;
                xtb.I(d, h14Var2.g(i3, this.q ? 1 : 0), ((g14) h14Var2.f.get(this.q ? 1 : 0)).g, i5, i2);
                drawable = new ColorDrawable(-16777216);
            } else {
                int i10 = i(xtb.Ee);
                int i11 = i(xtb.Fe);
                int i12 = i(xtb.Ge);
                int i13 = i(xtb.He);
                nl7 nl7Var2 = new nl7();
                nl7Var2.u(h14Var2.j(this.q ? 1 : 0).settings.intensity, nl7Var2.p);
                TLRPC.Document e = h14Var2.e();
                if (nl7Var2.H == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    nl7Var2.H = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    nl7Var2.H.p0(nl7Var2.I);
                    if (nl7Var2.J) {
                        nl7Var2.H.I();
                    }
                }
                nl7Var2.H.d0(dr5.b(e), "80_80", null, null, null, 0);
                nl7Var2.H.N(1);
                nl7Var2.H.M(1);
                nl7Var2.h();
                nl7Var2.p(true, i10, i11, i12, i13);
                nl7Var2.w(i5);
                int e2 = nl7Var2.e();
                boolean z4 = this.q;
                f11 f11Var = new f11((Object) this, (Object) nl7Var2, (byte) 19);
                g14 g14Var2 = (g14) h14Var2.f.get(z4 ? 1 : 0);
                if (g14Var2 == null || g14Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long h = h14Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = g14Var2.c.gift;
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
                    dr5 b2 = dr5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new h12((Object) f11Var, h, (byte) 4);
                    cr5.z().J(imageReceiver2, null);
                }
                h14Var2 = h14Var;
                h14Var2.n(this.q ? 1 : 0, new vv1(this, h14Var2, z2, nl7Var2, e2));
                drawable = nl7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (nl7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new uv1(nl7Var, (byte) 0));
                ofFloat.addListener(new xv1(nl7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof nl7) {
                nl7 nl7Var3 = (nl7) drawable3;
                nl7Var3.t(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new uv1(nl7Var3, (byte) 1));
                ofFloat2.addListener(new yv1(nl7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (h14Var2 != null || this.G.l6 < 0) {
            c = 0;
        } else {
            if (xtb.I.o() == this.q) {
                O0 = xtb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (xtb.O0(string3) != null && !xtb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (xtb.O0(string4) != null && xtb.O0(string4).o()) {
                    str = string4;
                }
                O0 = this.q ? xtb.O0(str) : xtb.O0(str2);
            }
            c = 0;
            xtb.t(O0, false, this.q);
        }
        int i17 = ol.q(this.h)[c];
        m();
        n();
        o(this.h);
        t(1.0f);
    }

    public final void s() {
        bw1 bw1Var = this.G;
        if (bw1Var.Ba == null && this.f == null && this.g == null) {
            boolean z = bw1Var.T7() && !mka.C0;
            if (z || this.s) {
                this.s = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        xtb.J(a.b, false);
                    }
                    m();
                    n();
                }
                o(xtb.s0());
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
            a = a(T7 ? xtb.Fa : xtb.Zc, true);
        }
        if (this.C) {
            a2 = -1;
        } else {
            a2 = a(T7 ? xtb.Fa : xtb.ad, true);
        }
        if (this.C) {
            a3 = -1;
        } else {
            a3 = a(T7 ? xtb.Ha : xtb.ad, true);
        }
        if (!this.C) {
            i2 = a(T7 ? xtb.Ga : xtb.bd, true);
        }
        if (f != 1.0f) {
            i = lo2.f(f, this.z, i);
            a = lo2.f(f, this.v, a);
            a2 = lo2.f(f, this.w, a2);
            a3 = lo2.f(f, this.x, a3);
            i2 = lo2.f(f, this.y, i2);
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
        xtb.A1(a, getDrawable("drawableMsgStickerCheck"));
        xtb.A1(a, getDrawable("drawableMsgStickerClock"));
        xtb.A1(a, getDrawable("drawableMsgStickerHalfCheck"));
        xtb.A1(a, getDrawable("drawableMsgStickerPinned"));
        xtb.A1(a, getDrawable("drawableMsgStickerReplies"));
        xtb.A1(a, getDrawable("drawableMsgStickerViews"));
        xtb.A1(i2, getDrawable("drawableBotInline"));
        xtb.A1(i2, getDrawable("drawableBotLink"));
        xtb.A1(i2, getDrawable("drawableBotLock"));
        xtb.A1(i2, getDrawable("drawable_botInvite"));
        xtb.A1(i2, getDrawable("drawableCommentSticker"));
        xtb.A1(i2, getDrawable("drawableGoIcon"));
        xtb.A1(i2, getDrawable("drawableReplyIcon"));
        xtb.A1(i2, getDrawable("drawableShareIcon"));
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
