// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class w8f extends Drawable implements kn, zz, uv7 {
    public final a95 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final cn h;
    public final v8f n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    /* JADX WARN: Multi-variable type inference failed */
    public w8f(TLRPC.VideoSize videoSize, boolean z, int i) {
        a95 a95Var = new a95();
        this.a = a95Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = b6f.w0;
        this.b = i;
        this.d = z;
        a95Var.d(ro2.p(videoSize.background_colors.get(0).intValue(), yv7.d4), videoSize.background_colors.size() > 1 ? ro2.p(videoSize.background_colors.get(1).intValue(), yv7.d4) : 0, videoSize.background_colors.size() > 2 ? ro2.p(videoSize.background_colors.get(2).intValue(), yv7.d4) : 0, videoSize.background_colors.size() > 3 ? ro2.p(videoSize.background_colors.get(3).intValue(), yv7.d4) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            cn cnVar = new cn((i == 1 && z) ? 7 : i == 2 ? 15 : 8, b6f.w0, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id);
            this.h = cnVar;
            cnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            v8f v8fVar = new v8f(this);
            this.n = v8fVar;
            v8fVar.N0 = true;
            if (i == 1) {
                v8fVar.M(2);
            }
            d();
        }
    }

    @Override // zz
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            cn cnVar = this.h;
            if (cnVar != null) {
                cnVar.n(this);
            }
            v8f v8fVar = this.n;
            if (v8fVar != null) {
                v8fVar.J();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.J();
            }
        }
        if (this.x != null) {
            yv7.f(this.s).n(this, yv7.D0);
        }
    }

    @Override // zz
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.a1[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                cn cnVar = this.h;
                if (cnVar != null) {
                    cnVar.a(this);
                }
                v8f v8fVar = this.n;
                if (v8fVar != null) {
                    v8fVar.H();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.H();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                yv7.f(this.s).b(this, yv7.D0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        TLRPC.Document document;
        String str;
        String str2;
        String str3;
        sy6 e0 = sy6.e0(this.s);
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = this.x;
        TLRPC.TL_messages_stickerSet o0 = e0.o0(tL_videoSizeStickerMarkup.stickerset, false);
        if (o0 != null) {
            this.w = true;
            for (int i = 0; i < o0.documents.size(); i++) {
                if (o0.documents.get(i).id == tL_videoSizeStickerMarkup.sticker_id) {
                    TLRPC.Document document2 = o0.documents.get(i);
                    boolean z = this.d;
                    byte b = this.b;
                    if (z && b == 1) {
                        str3 = "50_50";
                    } else {
                        if (b != 2) {
                            document = null;
                            str = null;
                            str2 = "50_50_firstframe";
                            this.n.W(yt5.b(document2), str2, yt5.b(document), str, null, null, at3.f(document2, aje.g6, 0.2f, null), 0L, "tgs", document2, 0);
                            if (b != 3) {
                                this.r.X(yt5.b(document2), "100_100", null, null, null, 0L, "tgs", document2, 0);
                                return;
                            }
                            return;
                        }
                        str3 = "100_100";
                    }
                    str2 = str3;
                    str = "50_50_firstframe";
                    document = document2;
                    this.n.W(yt5.b(document2), str2, yt5.b(document), str, null, null, at3.f(document2, aje.g6, 0.2f, null), 0L, "tgs", document2, 0);
                    if (b != 3) {
                    }
                }
            }
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yv7.D0 || this.w) {
            return;
        }
        d();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f = getBounds().left;
        float f2 = getBounds().top;
        float f3 = getBounds().right;
        float f4 = getBounds().bottom;
        a95 a95Var = this.a;
        a95Var.b(f, f2, f3, f4);
        Paint paint = a95Var.c;
        if (this.e != null) {
            this.c = r1.a1[0];
        }
        float f5 = this.c;
        if (f5 == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(a95Var.h, f5, f5, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        cn cnVar = this.h;
        if (cnVar != null) {
            tm tmVar = cnVar.k;
            if (tmVar != null) {
                tmVar.o0((int) ((width << 1) * 0.13f));
            }
            cnVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            cnVar.draw(canvas);
        }
        v8f v8fVar = this.n;
        if (v8fVar != null) {
            float f6 = width << 1;
            v8fVar.o0((int) (0.13f * f6));
            v8fVar.g0(centerX - width, centerY - width, f6, f6);
            v8fVar.g(canvas);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this == obj) {
            return true;
        }
        if (obj == null || w8f.class != obj.getClass()) {
            return false;
        }
        w8f w8fVar = (w8f) obj;
        cn cnVar = w8fVar.h;
        if (this.b != w8fVar.b) {
            return false;
        }
        a95 a95Var = this.a;
        int i = a95Var.d;
        a95 a95Var2 = w8fVar.a;
        if (i != a95Var2.d || a95Var.e != a95Var2.e || a95Var.f != a95Var2.f || a95Var.g != a95Var2.g) {
            return false;
        }
        cn cnVar2 = this.h;
        if (cnVar2 != null && cnVar != null) {
            return cnVar2.h() == cnVar.h();
        }
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
        return tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = w8fVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // kn
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        cn cnVar = this.h;
        if (cnVar != null) {
            cnVar.setAlpha(i);
        }
    }

    @Override // zz
    public final void a(sa9 sa9Var) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
