// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yf4 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new yf4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        qy5 qy5Var;
        int i;
        cg4 cg4Var = (cg4) view;
        cg4Var.Q = z;
        Bitmap bitmap = null;
        cg4Var.setHost(qscVar instanceof ag4 ? (ag4) qscVar : null);
        cg4Var.setScrimHidden(false);
        cg4Var.setAlpha(1.0f);
        cg4Var.setCollapse(0.0f);
        qz7 qz7Var = (qz7) zqcVar.H;
        bg4 bg4Var = (bg4) zqcVar.I;
        ImageReceiver imageReceiver = cg4Var.b;
        boolean z4 = cg4Var.M == qz7Var;
        cg4Var.M = qz7Var;
        cg4Var.N = bg4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = qz7Var.b;
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.j(qz7Var.a, qz7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize x = photo2 != null ? kj4.x(photo2.sizes, cm.M(48.0f), true, null, true) : null;
            if (x != null) {
                TLRPC.PhotoSize x2 = kj4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Y(qy5.i(x, tL_sponsoredMessage.photo), "48_48", (x2 == null || x2 == x) ? null : qy5.i(x2, tL_sponsoredMessage.photo), "48_48_b", ld0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.f0(ld0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = cg4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize x3 = arrayList != null ? kj4.x(arrayList, cm.a1(false), false, null, false) : null;
            if (x3 == null || (x3 instanceof TLRPC.TL_photoStrippedSize)) {
                imageReceiver2.f0(null);
                z3 = false;
            } else {
                int i2 = x3.w;
                int i3 = x3.h;
                if (document != null) {
                    ArrayList<TLRPC.DocumentAttribute> arrayList2 = document.attributes;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TLRPC.DocumentAttribute documentAttribute = arrayList2.get(i4);
                        i4++;
                        TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                        if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize)) {
                            int i5 = documentAttribute2.w;
                            if (i5 > 0 && (i = documentAttribute2.h) > 0) {
                                i3 = i;
                                i2 = i5;
                            }
                        }
                    }
                }
                cg4Var.O = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = py5.i(arrayList);
                TLRPC.PhotoSize x4 = kj4.x(arrayList, 40, false, null, false);
                qy5 i7 = photo != null ? qy5.i(x3, photo) : qy5.c(x3, document);
                if (x4 == null || x4 == x3) {
                    qy5Var = null;
                } else {
                    qy5Var = photo != null ? qy5.i(x4, photo) : qy5.c(x4, document);
                }
                imageReceiver2.Y(i7, null, qy5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            cg4Var.P = z3;
            cg4Var.U = bitmap;
        }
        cg4Var.e.setTypeface(bg4Var.d ? cm.o() : Typeface.DEFAULT);
        qz7Var.getClass();
        cg4Var.d0 = new CharSequence[0];
        cg4Var.setContentDescription(bg4Var.c + ", " + qz7Var.c + ", " + qz7Var.d);
        cg4Var.p();
        cg4Var.requestLayout();
        cg4Var.invalidate();
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.H == zqcVar2.H && Objects.equals(zqcVar.I, zqcVar2.I) && zqcVar.j == zqcVar2.j;
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new cg4(context, f6cVar);
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.d == zqcVar2.d;
    }
}
