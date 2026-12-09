// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipException;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class xea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ xea(a54 a54Var, js4 js4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = a54Var;
        this.e = js4Var;
        this.d = tLObject;
        this.f = stickerSet;
        this.h = document;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x040a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        ArrayList arrayList;
        LongSparseIntArray longSparseIntArray;
        wn6 wn6Var;
        wn6 wn6Var2;
        SparseIntArray sparseIntArray;
        wn6 wn6Var3;
        boolean z;
        int i;
        wn6 wn6Var4;
        ArrayList arrayList2;
        int i2;
        wn6 wn6Var5;
        long j;
        wn6 wn6Var6;
        xea xeaVar = this;
        xi7 xi7Var = (xi7) xeaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) xeaVar.d;
        wn6 wn6Var7 = (wn6) xeaVar.e;
        wn6 wn6Var8 = (wn6) xeaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) xeaVar.h;
        ArrayList arrayList3 = xi7Var.y;
        SparseIntArray sparseIntArray2 = xi7Var.U1;
        wn6 wn6Var9 = xi7Var.U;
        wn6 wn6Var10 = xi7Var.V;
        SparseArray sparseArray = xi7Var.X;
        ndc ndcVar = xi7Var.l4;
        wn6 wn6Var11 = xi7Var.T;
        Long l = 0L;
        long j2 = 0;
        xi7Var.k4(tL_messages_dialogs.users, true);
        xi7Var.d4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < wn6Var7.m()) {
            Long l2 = l;
            long j3 = wn6Var7.j(i3);
            if (o21.a) {
                longSparseIntArray = longSparseIntArray2;
                mf4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) wn6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) wn6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) wn6Var8.f(dialog.id);
            boolean z2 = xeaVar.b;
            if (dialog2 == null) {
                if (o21.a) {
                    mf4.b("processDialogsUpdate dialog null");
                }
                wn6Var = wn6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                wn6Var11.k(j3, dialog);
                wn6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    wn6Var2 = wn6Var8;
                    if (z2) {
                        xi7Var.J(dialog, null, j2);
                    }
                    if (o21.a) {
                        mf4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        pa7 pa7Var = (pa7) arrayList5.get(i4);
                        if (pa7Var != null) {
                            wn6Var6 = wn6Var8;
                            if (pa7Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(pa7Var.f1(), pa7Var);
                                xi7Var.O = Math.min(xi7Var.O, pa7Var.k.date);
                                long j4 = pa7Var.k.random_id;
                                if (j4 != j2) {
                                    wn6Var10.k(j4, pa7Var);
                                }
                            }
                        } else {
                            wn6Var6 = wn6Var8;
                        }
                        i4++;
                        wn6Var8 = wn6Var6;
                    }
                    wn6Var2 = wn6Var8;
                    if (o21.a) {
                        mf4.b("processDialogsUpdate new message not null");
                    }
                }
                if (ndcVar.v(j3)) {
                    ndcVar.e(j3);
                }
                sparseIntArray = sparseIntArray2;
                wn6Var4 = wn6Var9;
                i = i3;
            } else {
                wn6Var = wn6Var7;
                wn6Var2 = wn6Var8;
                if (o21.a) {
                    mf4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    wn6 wn6Var12 = wn6Var9;
                    if (xi7Var.p0.contains(Long.valueOf(dialog2.id))) {
                        wn6Var3 = wn6Var12;
                        xi7Var.getNotificationCenter().k(dv7.g1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        wn6Var3 = wn6Var12;
                    }
                } else {
                    wn6Var3 = wn6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    xi7Var.getNotificationCenter().k(dv7.d5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    xi7Var.getNotificationCenter().k(dv7.e5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                wn6 wn6Var13 = wn6Var3;
                ArrayList arrayList6 = (ArrayList) wn6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((pa7) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (o21.a) {
                    i = i3;
                    StringBuilder sb = new StringBuilder("processDialogsUpdate oldMsgs (count = ");
                    sb.append(arrayList6 == null ? "null" : Integer.valueOf(arrayList6.size()));
                    sb.append(") old top_message = ");
                    sb.append(dialog2.top_message);
                    sb.append(" new top_message = ");
                    sb.append(dialog.top_message);
                    sb.append("  unread_count =");
                    sb.append(dialog2.unread_count);
                    sb.append(" fromCache=");
                    sb.append(z2);
                    mf4.b(sb.toString());
                    mf4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            wn6Var4 = wn6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                xi7Var.J(dialog, null, 0L);
                                if (!o21.a) {
                                    mf4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                xeaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                wn6Var7 = wn6Var;
                                wn6Var8 = wn6Var2;
                                sparseIntArray2 = sparseIntArray;
                                wn6Var9 = wn6Var4;
                            }
                        }
                    }
                    wn6Var11.k(j3, dialog);
                    wn6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        pa7 pa7Var2 = (pa7) arrayList6.get(i12);
                        if (pa7Var2 != null) {
                            i2 = i12;
                            wn6Var5 = wn6Var13;
                            if (pa7Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(pa7Var2.f1());
                                long j5 = pa7Var2.k.random_id;
                                if (j5 != 0) {
                                    wn6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            wn6Var5 = wn6Var13;
                        }
                        i12 = i2 + 1;
                        wn6Var13 = wn6Var5;
                    }
                    wn6Var4 = wn6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            pa7 pa7Var3 = (pa7) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                pa7 pa7Var4 = (pa7) arrayList6.get(i14);
                                if (pa7Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (pa7Var4.f1() == pa7Var3.f1()) {
                                        pa7Var3.Z = pa7Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (pa7Var3 != null && pa7Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(pa7Var3.f1(), pa7Var3);
                                xi7Var.O = Math.min(xi7Var.O, pa7Var3.k.date);
                                long j6 = pa7Var3.k.random_id;
                                if (j6 != 0) {
                                    wn6Var10.k(j6, pa7Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (ndcVar.v(j3)) {
                        ndcVar.e(j3);
                    }
                    if (z2) {
                        j = 0;
                        xi7Var.J(dialog, null, 0L);
                        if (!o21.a) {
                        }
                        i3 = i + 1;
                        xeaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        wn6Var7 = wn6Var;
                        wn6Var8 = wn6Var2;
                        sparseIntArray2 = sparseIntArray;
                        wn6Var9 = wn6Var4;
                    }
                } else {
                    if (z || xi7.E3(arrayList5) > xi7.E3(arrayList6)) {
                        wn6Var11.k(j3, dialog);
                        wn6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            pa7 pa7Var5 = (pa7) arrayList6.get(i15);
                            if (pa7Var5 != null && pa7Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(pa7Var5.f1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                pa7 pa7Var6 = (pa7) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    pa7 pa7Var7 = (pa7) arrayList6.get(i17);
                                    if (pa7Var7 != null && pa7Var7.f1() == pa7Var6.f1()) {
                                        pa7Var6.Z = pa7Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (pa7Var6 != null && pa7Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(pa7Var6.f1(), pa7Var6);
                                    xi7Var.O = Math.min(xi7Var.O, pa7Var6.k.date);
                                    long j7 = pa7Var6.k.random_id;
                                    if (j7 != 0) {
                                        wn6Var10.k(j7, pa7Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((pa7) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                wn6Var10.l(j8);
                            }
                        }
                        if (ndcVar.v(j3)) {
                            ndcVar.e(j3);
                        }
                    }
                    wn6Var4 = wn6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            xeaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            wn6Var7 = wn6Var;
            wn6Var8 = wn6Var2;
            sparseIntArray2 = sparseIntArray;
            wn6Var9 = wn6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = wn6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) wn6Var11.n(i19);
            if (xi7Var.w0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        xi7Var.i5(null);
        xi7Var.getNotificationCenter().k(dv7.r, new Object[0]);
        xi7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04cd A[Catch: all -> 0x04d3, TRY_LEAVE, TryCatch #3 {all -> 0x04d3, blocks: (B:191:0x04c5, B:193:0x04cd), top: B:190:0x04c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0560  */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v25 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        File file;
        boolean z;
        boolean renameTo;
        boolean z2;
        String str;
        ?? r14;
        String str2;
        String str3;
        Bitmap bitmap;
        char c;
        byte b = 13;
        byte b2 = 4;
        char c2 = '\b';
        byte b3 = 3;
        boolean z3 = true;
        z3 = true;
        int i2 = 0;
        switch (this.a) {
            case 0:
                qfa qfaVar = (qfa) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                kw1 kw1Var = (kw1) this.f;
                String str4 = (String) this.h;
                boolean z4 = this.b;
                if (tLObject == null) {
                    dk.n0(kw1Var, str4, false, z4);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    ny7.b(false, qfaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    ny7.b(false, qfaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        dk.n0(kw1Var, str4, false, z4);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                vk1 vk1Var = (vk1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z5 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                        v11.u(vk1Var.getContext(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject2).url);
                        if (z5) {
                            vk1Var.I(true);
                        }
                    }
                    vk1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(vk1Var.o0).sendRequest(new TL_account.getPassword(), new ik1((Object) vk1Var, (Object) twoStepVerificationActivity, z5, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    m41.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.t0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = kh6.M0(2131751255, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = nwb.j5;
                lxb.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((kh6.a0 ? 5 : 3) | 48);
                textView.setText(bm.V2(kh6.M0(2131742355, null)));
                linearLayout.addView(textView, k1f.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(kh6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), kh6.a0 ? 0 : bm.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                lxb.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                lxb.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((kh6.a0 ? 5 : 3) | 48);
                textView2.setText(bm.V2(kh6.M0(2131751258, null)));
                if (kh6.a0) {
                    linearLayout2.addView(textView2, k1f.o(-1, -2));
                    linearLayout2.addView(imageView, k1f.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, k1f.o(-2, -2));
                    linearLayout2.addView(textView2, k1f.o(-1, -2));
                }
                LinearLayout l = lu2.l(activity, 0);
                linearLayout.addView(l, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(kh6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), kh6.a0 ? 0 : bm.M(11.0f), 0);
                lxb.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                lxb.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((kh6.a0 ? 5 : 3) | 48);
                textView3.setText(bm.V2(kh6.M0(2131751257, null)));
                if (kh6.a0) {
                    l.addView(textView3, k1f.o(-1, -2));
                    i = 5;
                    l.addView(imageView2, k1f.r(-2, -2, 5));
                } else {
                    i = 5;
                    l.addView(imageView2, k1f.o(-2, -2));
                    l.addView(textView3, k1f.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(kh6.M0(2131751249, null), new yj1(vk1Var));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    lxb.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    op9.q(textView4, (kh6.a0 ? i : 3) | 48, null, 2131751256);
                    linearLayout.addView(textView4, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(kh6.M0(2131747497, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((kw1) this.f).Y8((vd2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                kw1 kw1Var2 = (kw1) this.f;
                de deVar = (de) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z6 = this.b;
                pa7 pa7Var = (pa7) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    deVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z6) {
                    kw1Var2.createArticleViewer(false).L(pa7Var, tL_webPage, null, null);
                    return;
                }
                try {
                    bm.u2(pa7Var, kw1Var2.getParentActivity(), kw1Var2.Da, false);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    kw1Var2.F4(pa7Var);
                    return;
                }
            case 5:
                qb2 qb2Var = (qb2) this.c;
                TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = (TLRPC.TL_channels_toggleUsername) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.f;
                boolean z7 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                sb2 sb2Var = qb2Var.a;
                tb2 tb2Var = sb2Var.j3;
                tb2Var.Q.remove(tL_channels_toggleUsername.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    sb2Var.G1(tL_username, !z7, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    sb2Var.G1(tL_username, z7, true);
                    tb2Var.b0();
                } else {
                    bm.f3(new bg7(qb2Var, tL_username, z7, b));
                }
                tb2Var.getMessagesController().J5(tL_username.username, tb2Var.Y, tL_username.active);
                return;
            case 6:
                sx2 sx2Var = (sx2) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z8) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User X1 = sx2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
                            String str5 = X1.phone;
                            px2 px2Var = (px2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (px2Var == null) {
                                String a = px2.a(X1.first_name, X1.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(X1);
                            } else if (px2Var.m == null) {
                                px2Var.m = X1;
                            }
                        }
                    }
                }
                Collator u = sx2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new so0(u, b3));
                }
                Collections.sort(arrayList2, new so0(u, b2));
                bm.f3(new ex2(sx2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                r33 r33Var = (r33) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                l61 l61Var = (l61) this.e;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            js8.u(r33Var.E, r33Var.H0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    xi7.s1(r33Var.a).k4(groupcall.users, false);
                    xi7.s1(r33Var.a).d4(groupcall.chats, false);
                    if (LaunchActivity.H1 == null) {
                        r33Var.T1 = false;
                        l61Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    r33Var.dismiss();
                    ptc.g(LaunchActivity.H1, r33Var.a, tL_inputGroupCall, z9, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                xi7.s1(r33Var.a).k4(updates.users, false);
                xi7.s1(r33Var.a).d4(updates.chats, false);
                ArrayList y0 = xi7.y0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = y0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = y0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.b(new ix2((Object) r33Var, (Object) updates, (byte) 10));
                if (groupCall2 == null || LaunchActivity.H1 == null) {
                    r33Var.T1 = false;
                    l61Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                r33Var.dismiss();
                ptc.g(LaunchActivity.H1, r33Var.a, tL_inputGroupCall2, z9, groupCall2, hashSet);
                return;
            case 8:
                ((a54) this.c).J((js4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                re4 re4Var = (re4) this.c;
                File file2 = (File) this.d;
                File file3 = (File) this.e;
                File file4 = (File) this.f;
                File file5 = (File) this.h;
                boolean z10 = this.b;
                if (file2 != null) {
                    file2.delete();
                }
                if (file3 != null) {
                    file3.delete();
                }
                if (file4 != null) {
                    file4.delete();
                }
                if (file5 != null) {
                    if (re4Var.a1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            hf4.p(gZIPInputStream, re4Var.K0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = re4Var.K0;
                            z = false;
                            try {
                                re4Var.a1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                re4Var.a1 = z;
                                if (re4Var.a1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = bm.a;
                                mf4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (o21.a) {
                                    mf4.d("unable to ungzip temp = " + file5 + " to final = " + re4Var.L0);
                                }
                                file5 = file;
                                if (re4Var.a1) {
                                }
                            }
                        } catch (ZipException unused3) {
                            z = false;
                        } catch (Throwable th2) {
                            th = th2;
                            file = file5;
                        }
                        file5 = file;
                    }
                    if (re4Var.a1) {
                        Utilities.d.b(new he4(re4Var, (byte) 5));
                        return;
                    }
                    if (re4Var.p0 instanceof TLRPC.TL_theme) {
                        try {
                            renameTo = bm.E(file5, re4Var.L0);
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = bm.E(file5, re4Var.L0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    mf4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new me4(re4Var, z10, z3 ? (byte) 1 : (byte) 0));
                            return;
                        }
                    } else {
                        try {
                            if (re4Var.c1 != null) {
                                synchronized (re4.m1) {
                                    try {
                                        re4Var.L0 = new File(re4Var.T0, re4Var.s);
                                        int i6 = 1;
                                        while (re4Var.L0.exists()) {
                                            int lastIndexOf = re4Var.s.lastIndexOf(46);
                                            re4Var.L0 = new File(re4Var.T0, lastIndexOf > 0 ? re4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + re4Var.s.substring(lastIndexOf) : re4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            renameTo = file5.renameTo(re4Var.L0);
                        } catch (Exception e3) {
                            mf4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new me4(re4Var, z10, z3 ? (byte) 1 : (byte) 0));
                            return;
                        }
                    }
                    z2 = renameTo;
                    if (!z2 && re4Var.m0 == 3) {
                        z2 = bm.E(file5, re4Var.L0);
                        if (z2) {
                            re4Var.L0.delete();
                        }
                    }
                    if (z2) {
                        re4Var.O0 = true;
                        if (re4Var.c1 != null && re4Var.L0.exists()) {
                            ff4 ff4Var = re4Var.g0;
                            uy uyVar = re4Var.c1;
                            File file6 = re4Var.L0;
                            tf4 tf4Var = ff4Var.e.d;
                            long j = uyVar.b;
                            int i7 = uyVar.c;
                            byte b4 = uyVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            tf4Var.getClass();
                            tf4Var.i(new qf4(tf4Var, j, i7, b4, file7, 0));
                        }
                    } else {
                        if (o21.a) {
                            mf4.d("unable to rename temp = " + file5 + " to final = " + re4Var.L0 + " retry = " + re4Var.m0);
                        }
                        int i8 = re4Var.m0 + 1;
                        re4Var.m0 = i8;
                        if (i8 < 3) {
                            re4Var.Y = (byte) 1;
                            Utilities.d.c(new me4(re4Var, z10, (byte) 0), 200L);
                            return;
                        } else {
                            re4Var.L0 = file5;
                            re4Var.O0 = false;
                        }
                    }
                }
                Utilities.d.b(new me4(re4Var, z10, z3 ? (byte) 1 : (byte) 0));
                return;
            case 10:
                x57 x57Var = (x57) this.c;
                Pair pair = (Pair) this.d;
                x57Var.b.i.w(((Integer) pair.first).intValue(), (n57) pair.second, (eg6) this.e, (cz6) this.f, (IOException) this.h, this.b);
                return;
            case 11:
                a();
                return;
            case 12:
                String str6 = (String) this.h;
                String str7 = (String) this.c;
                boolean z11 = this.b;
                HashSet hashSet2 = (HashSet) this.d;
                c8 c8Var = (c8) this.e;
                iwb iwbVar = (iwb) this.f;
                if (!TextUtils.equals(str6, str7) && (!z11 || !hashSet2.contains(str6))) {
                    z3 = false;
                }
                c8Var.setRightIcon(z3 ? R.drawable.news_menu_check : 0);
                if (z3 && c8Var.getRightIcon() != null) {
                    c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.G6, iwbVar), PorterDuff.Mode.SRC_IN));
                }
                c8Var.setPadding(bm.M(16.0f), 0, bm.M(15.0f), 0);
                return;
            case 13:
                nt7 nt7Var = (nt7) this.c;
                ic6 ic6Var = (ic6) this.d;
                boolean z12 = this.b;
                String str8 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (nt7Var.a.getParentActivity() != null) {
                    wz5 L = wz5.L(nt7Var.a, ic6Var);
                    j2a e4 = nt7Var.e(L);
                    if (z12 && nt7Var.a().n4.x0.f) {
                        str = null;
                        r14 = 0;
                        L.b(R.drawable.ic_gram, kh6.M0(2131742581, null), new jt7(nt7Var, str8, b2), false);
                    } else {
                        str = null;
                        r14 = 0;
                    }
                    L.b(R.drawable.msg_copy, kh6.M0(2131742736, str), new kt7(nt7Var, e4, str8, r14), r14);
                    if (z12) {
                        L.b(R.drawable.msg_search, kh6.M0(2131742454, str), new jt7(nt7Var, str8, (byte) 5), r14);
                        L.k();
                        if (userArr[r14] != null) {
                            L.j(nt7Var.a.getCurrentAccount(), userArr[r14].id, new sk7(nt7Var, userArr, (byte) 14));
                        } else {
                            L.p(13, -1, kh6.M0(2131742782, null));
                        }
                    }
                    nt7Var.h(e4, L, ic6Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                h3b h3bVar = (h3b) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                ea5 ea5Var = (ea5) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z13 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = h3bVar.O1;
                if (h3bVar.getContext() != null) {
                    if (tL_error4 != null && ea5Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        ea5Var.a(Boolean.TRUE);
                        return;
                    }
                    if (ea5Var != null) {
                        ea5Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        h3bVar.K1(tL_error4, twoStepVerificationActivity2, z13);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.t0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof TL_stars.starGiftWithdrawalUrl) {
                        v11.w(h3bVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            m41.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique v1 = h3bVar.v1();
                    c D = c.D(h3bVar.a);
                    if (v1 != null) {
                        str2 = v1.gift_address;
                        str3 = v1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    d75 d75Var = D.B;
                    bm.r(d75Var);
                    D.y = str2;
                    D.z = str3;
                    D.A = 0;
                    D.B().d();
                    D.H().h();
                    D.M();
                    int i9 = D.A;
                    long[] jArr = c.U;
                    if (i9 < 7) {
                        D.A = i9 + 1;
                        bm.g3(d75Var, jArr[i9]);
                    }
                    long e5 = njc.h(h3bVar.a).e();
                    s5b.v(h3bVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        s5b.v(h3bVar.a, false).M(j2);
                    }
                    if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
                        int i10 = h3bVar.a;
                        String str9 = v1.slug;
                        HashMap hashMap3 = b18.a;
                        if (!TextUtils.isEmpty(str9)) {
                            bm.g3(new xp1(i10, 0, str9, z3), b18.c[0]);
                        }
                        bm.f3(new n0b(new mta((byte) 3), v1.getDocument(), kh6.M0(2131750053, null), b3));
                    }
                    h3bVar.dismiss();
                    return;
                }
                return;
            default:
                s1d s1dVar = (s1d) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z14 = this.b;
                er3 er3Var = u3d.a;
                int i11 = 0;
                while (true) {
                    int i12 = dv7.J4;
                    if (i11 >= 288) {
                        int i13 = 0;
                        while (i13 < 288) {
                            for (int i14 = i2; i14 < 288; i14++) {
                                iArr4[i14] = iArr3[(i14 * dv7.K4) + i13];
                            }
                            int i15 = i2;
                            while (i15 < 288) {
                                int min = Math.min(i12, i15 + 8);
                                int i16 = 128;
                                for (int max = Math.max(i2, i15 - 8); max <= min; max++) {
                                    int i17 = iArr4[max];
                                    if (i17 < 8) {
                                        int i18 = max - i15;
                                        int i19 = (i18 * i18) + (i17 * i17);
                                        if (i19 < i16) {
                                            i16 = i19;
                                        }
                                    }
                                }
                                iArr3[(i15 * dv7.K4) + i13] = u3d.b[i16];
                                i15++;
                                i12 = dv7.J4;
                                i2 = 0;
                            }
                            i13++;
                            i12 = dv7.J4;
                            i2 = 0;
                        }
                        int i20 = 0;
                        while (i20 < 82944) {
                            int i21 = iArr[i20];
                            int i22 = i21 >>> 24;
                            int max2 = Math.max(iArr3[i20], i22);
                            if (i22 != 255) {
                                if (i22 == 0) {
                                    i21 = 16777215 | (max2 << 24);
                                } else {
                                    int i23 = ((255 - i22) * max2) / dv7.d4;
                                    int i24 = i22 + i23;
                                    int i25 = ((i21 >> 16) & dv7.d4) * i22;
                                    int i26 = i23 * dv7.d4;
                                    c = c2;
                                    i21 = ((((i21 & dv7.d4) * i22) + i26) / i24) | (i24 << 24) | (((i25 + i26) / i24) << 16) | ((((((i21 >> 8) & dv7.d4) * i22) + i26) / i24) << 8);
                                    iArr2[i20] = i21;
                                    i20++;
                                    c2 = c;
                                }
                            }
                            c = c2;
                            iArr2[i20] = i21;
                            i20++;
                            c2 = c;
                        }
                        if (z14) {
                            int i27 = 0;
                            for (int i28 = 0; i28 < 82944; i28 += 7) {
                                if ((iArr2[i28] >>> 24) > 0) {
                                    i27++;
                                }
                            }
                            if (i27 > 592) {
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, dv7.K4, dv7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(dv7.F2, dv7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                bm.f3(new szc(s1dVar, iArr2, bitmap, (byte) 5));
                                return;
                            }
                        }
                        bitmap = null;
                        bm.f3(new szc(s1dVar, iArr2, bitmap, (byte) 5));
                        return;
                    }
                    int i29 = i11 * dv7.K4;
                    int i30 = 8;
                    for (int i31 = 0; i31 < 288; i31++) {
                        int i32 = i29 + i31;
                        i30 = (iArr[i32] >>> 24) >= 128 ? 0 : Math.min(i30 + 1, 8);
                        iArr3[i32] = i30;
                    }
                    int i33 = 8;
                    while (i12 >= 0) {
                        int i34 = i29 + i12;
                        i33 = iArr3[i34] == 0 ? 0 : Math.min(i33 + 1, 8);
                        if (i33 < iArr3[i34]) {
                            iArr3[i34] = i33;
                        }
                        i12--;
                    }
                    i11++;
                }
        }
    }

    public /* synthetic */ xea(kw1 kw1Var, vd2 vd2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = kw1Var;
        this.c = vd2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ xea(qb2 qb2Var, TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = qb2Var;
        this.e = tL_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ xea(sx2 sx2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = sx2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ xea(r33 r33Var, TLObject tLObject, l61 l61Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = r33Var;
        this.d = tLObject;
        this.e = l61Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ xea(kw1 kw1Var, de deVar, boolean[] zArr, boolean z, pa7 pa7Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = kw1Var;
        this.c = deVar;
        this.d = zArr;
        this.b = z;
        this.e = pa7Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ xea(nt7 nt7Var, ic6 ic6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = nt7Var;
        this.d = ic6Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ xea(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ xea(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ xea(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ xea(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, iwb iwbVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = iwbVar;
    }
}
