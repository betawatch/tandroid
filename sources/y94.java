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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y94 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new y94());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        mp5 mp5Var;
        int i;
        ca4 ca4Var = (ca4) view;
        ca4Var.N = z;
        Bitmap bitmap = null;
        ca4Var.setHost(odcVar instanceof aa4 ? (aa4) odcVar : null);
        ca4Var.setScrimHidden(false);
        ca4Var.setAlpha(1.0f);
        ca4Var.setCollapse(0.0f);
        fp7 fp7Var = (fp7) accVar.H;
        ba4 ba4Var = (ba4) accVar.I;
        ImageReceiver imageReceiver = ca4Var.b;
        boolean z4 = ca4Var.J == fp7Var;
        ca4Var.J = fp7Var;
        ca4Var.K = ba4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = fp7Var.b;
            rb0 rb0Var = new rb0((trb) null);
            rb0Var.j(fp7Var.a, fp7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize x = photo2 != null ? zc4.x(photo2.sizes, hl.M(48.0f), true, null, true) : null;
            if (x != null) {
                TLRPC.PhotoSize x2 = zc4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Z(mp5.i(x, tL_sponsoredMessage.photo), "48_48", (x2 == null || x2 == x) ? null : mp5.i(x2, tL_sponsoredMessage.photo), "48_48_b", rb0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.g0(rb0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = ca4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize x3 = arrayList != null ? zc4.x(arrayList, hl.Z0(false), false, null, false) : null;
            if (x3 == null || (x3 instanceof TLRPC.TL_photoStrippedSize)) {
                imageReceiver2.g0(null);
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
                ca4Var.L = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = lp5.i(arrayList);
                TLRPC.PhotoSize x4 = zc4.x(arrayList, 40, false, null, false);
                mp5 i7 = photo != null ? mp5.i(x3, photo) : mp5.c(x3, document);
                if (x4 == null || x4 == x3) {
                    mp5Var = null;
                } else {
                    mp5Var = photo != null ? mp5.i(x4, photo) : mp5.c(x4, document);
                }
                imageReceiver2.Z(i7, null, mp5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            ca4Var.M = z3;
            ca4Var.R = bitmap;
        }
        ca4Var.e.setTypeface(ba4Var.d ? hl.o() : Typeface.DEFAULT);
        fp7Var.getClass();
        ca4Var.a0 = new CharSequence[0];
        ca4Var.setContentDescription(ba4Var.c + ", " + fp7Var.c + ", " + fp7Var.d);
        ca4Var.p();
        ca4Var.requestLayout();
        ca4Var.invalidate();
    }

    @Override // zbc
    public final boolean c(acc accVar, acc accVar2) {
        return accVar.H == accVar2.H && Objects.equals(accVar.I, accVar2.I) && accVar.j == accVar2.j;
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new ca4(context, trbVar);
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.d == accVar2.d;
    }
}
