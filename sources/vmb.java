// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vmb extends m51 {
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0078 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0388  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vmb(Context context, TLObject tLObject, int i, int i2, TLRPC.Document document, krd krdVar) {
        super(context, krdVar);
        TLRPC.Document document2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document3;
        oz5 k;
        TLRPC.TL_messages_stickerSet o0;
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        if (z) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            stickerSet = tL_messages_stickerSet.set;
            ArrayList<TLRPC.Document> arrayList2 = tL_messages_stickerSet.documents;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                document3 = arrayList2.get(0);
                document2 = document3;
                if (stickerSet == null && document2 != null && (o0 = q57.e0(mfe.w0).o0(vh7.m1(document2), true)) != null) {
                    stickerSet = o0.set;
                }
                TLRPC.StickerSet stickerSet2 = stickerSet;
                if (document2 == null) {
                    TLObject y = stickerSet2 == null ? null : hk4.y(stickerSet2.thumbs, 90, false, null, false);
                    y = y == null ? document2 : y;
                    boolean z2 = y instanceof TLRPC.Document;
                    if (z2) {
                        k = oz5.c(hk4.y(document2.thumbs, 90, false, null, false), document2);
                    } else {
                        k = oz5.k((TLRPC.PhotoSize) y, document2, tLObject instanceof TLRPC.StickerSetCovered ? ((TLRPC.StickerSetCovered) tLObject).set.thumb_version : z ? ((TLRPC.TL_messages_stickerSet) tLObject).set.thumb_version : 0);
                    }
                    oz5 oz5Var = k;
                    if (z2 && (vh7.U2(document2, true) || vh7.Z4(document2) || vh7.E3(document2, false))) {
                        this.a.j(oz5.b(document2), "50_50", oz5Var, null, 0, tLObject);
                    } else if (oz5Var == null || oz5Var.p != 1) {
                        this.a.o(oz5Var, "50_50", "webp", null, tLObject);
                    } else {
                        this.a.o(oz5Var, "50_50", "tgs", null, tLObject);
                    }
                } else {
                    this.a.o(null, null, "webp", null, tLObject);
                }
                if (vh7.N4(document2)) {
                    this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                switch (i2) {
                    case 0:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(qo6.M0(2131748311, null));
                                this.c.setText(qo6.a0("MasksRemovedInfo", null, 2131748310, stickerSet2.title));
                                return;
                            }
                            boolean z3 = stickerSet2.emojis;
                            TextView textView = this.b;
                            if (!z3) {
                                textView.setText(qo6.M0(2131744306, null));
                                this.c.setText(qo6.a0("StickersRemovedInfo", null, 2131744305, stickerSet2.title));
                                return;
                            }
                            textView.setText(qo6.M0(2131751094, null));
                            TextView textView2 = this.c;
                            if (i > 1) {
                                textView2.setText(qo6.G(i, "EmojiRemovedMultipleInfo", new Object[0]));
                                return;
                            } else {
                                textView2.setText(qo6.a0("EmojiRemovedInfo", null, 2131751093, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 1:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(qo6.M0(2131748317, null));
                                this.c.setText(qo6.a0("MasksArchivedInfo", null, 2131748316, stickerSet2.title));
                                return;
                            }
                            boolean z4 = stickerSet2.emojis;
                            TextView textView3 = this.b;
                            if (z4) {
                                textView3.setText(qo6.M0(2131751110, null));
                                this.c.setText(qo6.a0("EmojiArchivedInfo", null, 2131751109, stickerSet2.title));
                                return;
                            } else {
                                textView3.setText(qo6.M0(2131744321, null));
                                this.c.setText(qo6.a0("StickersArchivedInfo", null, 2131744320, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 2:
                        if (stickerSet2 != null) {
                            if (stickerSet2.masks) {
                                this.b.setText(qo6.M0(2131754396, null));
                                this.c.setText(qo6.a0("AddMasksInstalledInfo", null, 2131754395, stickerSet2.title));
                                return;
                            }
                            boolean z5 = stickerSet2.emojis;
                            TextView textView4 = this.b;
                            if (!z5) {
                                textView4.setText(qo6.M0(2131754380, null));
                                this.c.setText(qo6.a0("AddStickersInstalledInfo", null, 2131754379, stickerSet2.title));
                                return;
                            }
                            textView4.setText(qo6.M0(2131754433, null));
                            TextView textView5 = this.c;
                            if (i > 1) {
                                textView5.setText(qo6.G(i, "AddEmojiMultipleInstalledInfo", new Object[0]));
                                return;
                            } else {
                                textView5.setText(qo6.a0("AddEmojiInstalledInfo", null, 2131754432, stickerSet2.title));
                                return;
                            }
                        }
                        return;
                    case 3:
                        this.b.setText(qo6.M0(2131745846, null));
                        this.c.setVisibility(8);
                        return;
                    case 4:
                        this.b.setText(qo6.M0(2131745847, null));
                        this.c.setVisibility(8);
                        return;
                    case 5:
                        this.b.setText(qo6.M0(2131754347, null));
                        this.c.setVisibility(8);
                        return;
                    case 6:
                        if (mfe.h(mfe.w0).p() || kq7.w1(mfe.w0).T3()) {
                            this.b.setText(qo6.a0("LimitReachedFavoriteStickers", null, 2131748605, Integer.valueOf(kq7.w1(mfe.w0).r4.n1.f())));
                            this.c.setText(qo6.a0("LimitReachedFavoriteStickersSubtitlePremium", null, 2131748603, new Object[0]));
                            return;
                        } else {
                            this.b.setText(qo6.a0("LimitReachedFavoriteStickers", null, 2131748605, Integer.valueOf(kq7.w1(mfe.w0).r4.m1.f())));
                            this.c.setText(an.S2(qo6.a0("LimitReachedFavoriteStickersSubtitle", null, 2131748604, Integer.valueOf(kq7.w1(mfe.w0).r4.n1.f())), -1, 2, new cj1(context, (byte) 22), null));
                            return;
                        }
                    case 7:
                        boolean p = mfe.h(mfe.w0).p();
                        if (!kq7.w1(mfe.w0).T3() && !p) {
                            this.b.setText(qo6.a0(null, null, 2131748608, Integer.valueOf(kq7.w1(mfe.w0).r4.k1.f())));
                            this.c.setText(an.S2(qo6.a0(null, null, 2131748607, Integer.valueOf(kq7.w1(mfe.w0).r4.l1.f())), -1, 2, new cj1(context, (byte) 23), null));
                            return;
                        } else {
                            TextView textView6 = this.b;
                            ft ftVar = kq7.w1(mfe.w0).r4;
                            textView6.setText(qo6.a0(null, null, 2131748608, Integer.valueOf((p ? ftVar.l1 : ftVar.k1).f())));
                            this.c.setText(qo6.M0(2131748606, null));
                            return;
                        }
                    default:
                        return;
                }
            }
            document3 = document;
            document2 = document3;
            if (stickerSet == null) {
                stickerSet = o0.set;
            }
            TLRPC.StickerSet stickerSet22 = stickerSet;
            if (document2 == null) {
            }
            if (vh7.N4(document2)) {
            }
            switch (i2) {
            }
        } else if (tLObject instanceof TLRPC.StickerSetCovered) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) tLObject;
            stickerSet = stickerSetCovered.set;
            TLRPC.Document document4 = stickerSetCovered.cover;
            if (document4 != null) {
                document3 = document4;
            } else if (stickerSetCovered.covers.isEmpty()) {
                if ((stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) && (arrayList = (tL_stickerSetFullCovered = (TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents) != null && !arrayList.isEmpty()) {
                    document3 = tL_stickerSetFullCovered.documents.get(0);
                }
                document3 = document;
            } else {
                document3 = stickerSetCovered.covers.get(0);
            }
            document2 = document3;
            if (stickerSet == null) {
            }
            TLRPC.StickerSet stickerSet222 = stickerSet;
            if (document2 == null) {
            }
            if (vh7.N4(document2)) {
            }
            switch (i2) {
            }
        } else {
            if (document == null && tLObject != null) {
                boolean z6 = a41.a;
                uz1.c(tLObject.getClass(), "Invalid type of the given setObject: ");
                throw null;
            }
            document2 = document;
            stickerSet = null;
            if (stickerSet == null) {
            }
            TLRPC.StickerSet stickerSet2222 = stickerSet;
            if (document2 == null) {
            }
            if (vh7.N4(document2)) {
            }
            switch (i2) {
            }
        }
    }
}
