// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ym {
    public static int m;
    public wm a;
    public Rect b;
    public ArrayList c;
    public View d;
    public long e;
    public boolean f;
    public boolean g;
    public int h;
    public boolean i;
    public ImageReceiver j;
    public int k;
    public long l;

    public static ym a(wm wmVar, boolean z, boolean z2) {
        int i = aec.t0;
        ym ymVar = new ym();
        ymVar.b = new Rect();
        ymVar.c = new ArrayList();
        ymVar.g = true;
        ymVar.k = -1;
        ymVar.a = wmVar;
        ymVar.f = z;
        ymVar.h = i;
        ymVar.i = z2;
        ymVar.e = System.currentTimeMillis();
        if (z2 && ga6.e(4112)) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            ymVar.j = imageReceiver;
            if (z) {
                imageReceiver.b = true;
            }
        }
        return ymVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x018a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        float f;
        Rect rect = this.b;
        ImageReceiver imageReceiver = this.j;
        ArrayList arrayList = this.c;
        boolean z = this.f;
        if (z) {
            long currentTimeMillis = System.currentTimeMillis();
            if (arrayList.size() < 12) {
                long j = currentTimeMillis - this.e;
                if (j < 1500 && j > 200 && currentTimeMillis - this.l > 50 && ((int) Utilities.c.nextLong()) % 6 == 0) {
                    xm xmVar = new xm(this);
                    xmVar.a();
                    arrayList.add(xmVar);
                    this.l = currentTimeMillis;
                }
            }
        } else if (this.g) {
            for (int i = 0; i < 7; i++) {
                xm xmVar2 = new xm(this);
                xmVar2.a();
                arrayList.add(xmVar2);
            }
        }
        if (imageReceiver != null && this.i && (imageReceiver.y() == null || !imageReceiver.y().v())) {
            if (z) {
                canvas.save();
                canvas.translate(rect.width() / 3.0f, 0.0f);
                imageReceiver.h(canvas, null);
                canvas.restore();
            } else {
                imageReceiver.h(canvas, null);
            }
        }
        canvas.save();
        canvas.translate(rect.left, rect.top);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            xm xmVar3 = (xm) arrayList.get(i2);
            float min = (Math.min(40.0f, 1000.0f / hm.r) / xmVar3.i) + xmVar3.h;
            xmVar3.h = min;
            float i3 = Utilities.i(min, 1.0f, 0.0f);
            xmVar3.h = i3;
            r53 r53Var = r53.g;
            float interpolation = r53Var.getInterpolation(i3);
            float R1 = hm.R1(xmVar3.a, xmVar3.c, interpolation);
            ym ymVar = xmVar3.l;
            wm wmVar = ymVar.a;
            float f2 = xmVar3.h;
            float R12 = f2 < 0.3f ? hm.R1(xmVar3.b, xmVar3.d, r53Var.getInterpolation(f2 / 0.3f)) : hm.R1(xmVar3.d, xmVar3.e, r53.i.getInterpolation((f2 - 0.3f) / 0.7f));
            float R13 = hm.R1(xmVar3.f, xmVar3.g, interpolation);
            if (!ymVar.f) {
                float height = ymVar.b.height() * 0.8f;
                if (R12 > height) {
                    f = 1.0f - Utilities.i((R12 - height) / hm.L(16.0f), 1.0f, 0.0f);
                    float f3 = (R13 / 2.0f) * f;
                    canvas.save();
                    if (xmVar3.j) {
                        canvas.scale(-1.0f, 1.0f, R1, R12);
                    }
                    canvas.rotate(xmVar3.k, R1, R12);
                    wmVar.setAlpha((int) (Utilities.i(xmVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
                    wmVar.setBounds((int) (R1 - f3), (int) (R12 - f3), (int) (R1 + f3), (int) (R12 + f3));
                    wmVar.draw(canvas);
                    wmVar.setAlpha(op7.d4);
                    canvas.restore();
                    if (((xm) arrayList.get(i2)).h < 1.0f) {
                        arrayList.remove(i2);
                        i2--;
                    }
                    i2++;
                }
            }
            f = 1.0f;
            float f32 = (R13 / 2.0f) * f;
            canvas.save();
            if (xmVar3.j) {
            }
            canvas.rotate(xmVar3.k, R1, R12);
            wmVar.setAlpha((int) (Utilities.i(xmVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
            wmVar.setBounds((int) (R1 - f32), (int) (R12 - f32), (int) (R1 + f32), (int) (R12 + f32));
            wmVar.draw(canvas);
            wmVar.setAlpha(op7.d4);
            canvas.restore();
            if (((xm) arrayList.get(i2)).h < 1.0f) {
            }
            i2++;
        }
        canvas.restore();
        View view = this.d;
        if (view != null) {
            view.invalidate();
        }
        this.g = false;
    }

    public final boolean c() {
        return System.currentTimeMillis() - this.e > 2500;
    }

    public final void d(View view) {
        this.a.o(view);
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null) {
            imageReceiver.K();
            imageReceiver.f();
        }
    }

    public final void e(int i, int i2, int i3, int i4) {
        Rect rect = this.b;
        rect.set(i, i2, i3, i4);
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null) {
            imageReceiver.j0(rect);
        }
    }

    public final void f(View view) {
        boolean z;
        boolean z2;
        TLRPC.TL_availableReaction tL_availableReaction;
        TLRPC.Document document;
        boolean z3 = this.f;
        int i = this.h;
        wm wmVar = this.a;
        wmVar.b(view);
        this.d = view;
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver == null || !this.i) {
            return;
        }
        imageReceiver.I();
        TLRPC.Document document2 = wmVar.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        String V = s67.V(document2, null, null);
        if (V == null || (tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(i).r.get(V)) == null || (document = tL_availableReaction.around_animation) == null) {
            z = true;
            z2 = false;
        } else {
            if (z3) {
                StringBuilder sb = new StringBuilder();
                int i2 = m;
                m = i2 + 1;
                imageReceiver.w1 = mk9.l(sb, i2, " ");
                int f = yw3.f();
                TLRPC.Document document3 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.d0(ep5.b(tL_availableReaction.around_animation), f + "_" + f + "_pcache_compress", null, null, document3, 0);
            } else {
                ep5 b = ep5.b(document);
                String a = h79.a();
                TLRPC.Document document4 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.d0(b, a, null, null, document4, 0);
            }
            z2 = z;
        }
        if (!z2) {
            String str = aec.h(i).e0;
            if (str != null && (tL_messages_stickerSet = iu6.d0(i).q0(str)) == null) {
                tL_messages_stickerSet = iu6.d0(i).o0(str);
            }
            if (tL_messages_stickerSet != null) {
                int i3 = this.k;
                if (i3 < 0) {
                    i3 = Math.abs(((int) Utilities.c.nextLong()) % tL_messages_stickerSet.documents.size());
                    this.k = i3;
                }
                if (z3) {
                    StringBuilder sb2 = new StringBuilder();
                    int i4 = m;
                    m = i4 + 1;
                    imageReceiver.w1 = mk9.l(sb2, i4, " ");
                    int f2 = yw3.f();
                    imageReceiver.d0(ep5.b(tL_messages_stickerSet.documents.get(this.k)), f2 + "_" + f2 + "_pcache_compress", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                } else {
                    imageReceiver.d0(ep5.b(tL_messages_stickerSet.documents.get(i3)), "60_60", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                }
                z2 = z;
            }
        }
        if (!z2) {
            imageReceiver.g0(new q49(R.raw.custom_emoji_reaction, hm.L(60.0f), hm.L(60.0f), false, null));
            return;
        }
        if (imageReceiver.y() != null) {
            imageReceiver.y().I(0, false, z);
        }
        imageReceiver.M(0);
    }
}
