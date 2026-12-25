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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_channels_toggleUsername;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class zna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ zna(n94 n94Var, vx4 vx4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = n94Var;
        this.e = vx4Var;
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
        jv6 jv6Var;
        jv6 jv6Var2;
        SparseIntArray sparseIntArray;
        jv6 jv6Var3;
        boolean z;
        int i;
        jv6 jv6Var4;
        ArrayList arrayList2;
        int i2;
        jv6 jv6Var5;
        long j;
        jv6 jv6Var6;
        zna znaVar = this;
        cq7 cq7Var = (cq7) znaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) znaVar.d;
        jv6 jv6Var7 = (jv6) znaVar.e;
        jv6 jv6Var8 = (jv6) znaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) znaVar.h;
        ArrayList arrayList3 = cq7Var.y;
        SparseIntArray sparseIntArray2 = cq7Var.X1;
        jv6 jv6Var9 = cq7Var.X;
        jv6 jv6Var10 = cq7Var.Y;
        SparseArray sparseArray = cq7Var.a0;
        yoc yocVar = cq7Var.o4;
        jv6 jv6Var11 = cq7Var.W;
        Long l = 0L;
        long j2 = 0;
        cq7Var.p4(tL_messages_dialogs.users, true);
        cq7Var.i4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < jv6Var7.m()) {
            Long l2 = l;
            long j3 = jv6Var7.j(i3);
            if (e41.a) {
                longSparseIntArray = longSparseIntArray2;
                rk4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) jv6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) jv6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) jv6Var8.f(dialog.id);
            boolean z2 = znaVar.b;
            if (dialog2 == null) {
                if (e41.a) {
                    rk4.b("processDialogsUpdate dialog null");
                }
                jv6Var = jv6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                jv6Var11.k(j3, dialog);
                jv6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    jv6Var2 = jv6Var8;
                    if (z2) {
                        cq7Var.J(dialog, null, j2);
                    }
                    if (e41.a) {
                        rk4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        qh7 qh7Var = (qh7) arrayList5.get(i4);
                        if (qh7Var != null) {
                            jv6Var6 = jv6Var8;
                            if (qh7Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(qh7Var.i1(), qh7Var);
                                cq7Var.R = Math.min(cq7Var.R, qh7Var.k.date);
                                long j4 = qh7Var.k.random_id;
                                if (j4 != j2) {
                                    jv6Var10.k(j4, qh7Var);
                                }
                            }
                        } else {
                            jv6Var6 = jv6Var8;
                        }
                        i4++;
                        jv6Var8 = jv6Var6;
                    }
                    jv6Var2 = jv6Var8;
                    if (e41.a) {
                        rk4.b("processDialogsUpdate new message not null");
                    }
                }
                if (yocVar.v(j3)) {
                    yocVar.e(j3);
                }
                sparseIntArray = sparseIntArray2;
                jv6Var4 = jv6Var9;
                i = i3;
            } else {
                jv6Var = jv6Var7;
                jv6Var2 = jv6Var8;
                if (e41.a) {
                    rk4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    jv6 jv6Var12 = jv6Var9;
                    if (cq7Var.s0.contains(Long.valueOf(dialog2.id))) {
                        jv6Var3 = jv6Var12;
                        cq7Var.getNotificationCenter().k(v28.g1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        jv6Var3 = jv6Var12;
                    }
                } else {
                    jv6Var3 = jv6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    cq7Var.getNotificationCenter().k(v28.h5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    cq7Var.getNotificationCenter().k(v28.i5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                jv6 jv6Var13 = jv6Var3;
                ArrayList arrayList6 = (ArrayList) jv6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((qh7) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (e41.a) {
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
                    rk4.b(sb.toString());
                    rk4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            jv6Var4 = jv6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                cq7Var.J(dialog, null, 0L);
                                if (!e41.a) {
                                    rk4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                znaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                jv6Var7 = jv6Var;
                                jv6Var8 = jv6Var2;
                                sparseIntArray2 = sparseIntArray;
                                jv6Var9 = jv6Var4;
                            }
                        }
                    }
                    jv6Var11.k(j3, dialog);
                    jv6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        qh7 qh7Var2 = (qh7) arrayList6.get(i12);
                        if (qh7Var2 != null) {
                            i2 = i12;
                            jv6Var5 = jv6Var13;
                            if (qh7Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(qh7Var2.i1());
                                long j5 = qh7Var2.k.random_id;
                                if (j5 != 0) {
                                    jv6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            jv6Var5 = jv6Var13;
                        }
                        i12 = i2 + 1;
                        jv6Var13 = jv6Var5;
                    }
                    jv6Var4 = jv6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            qh7 qh7Var3 = (qh7) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                qh7 qh7Var4 = (qh7) arrayList6.get(i14);
                                if (qh7Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (qh7Var4.i1() == qh7Var3.i1()) {
                                        qh7Var3.Z = qh7Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (qh7Var3 != null && qh7Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(qh7Var3.i1(), qh7Var3);
                                cq7Var.R = Math.min(cq7Var.R, qh7Var3.k.date);
                                long j6 = qh7Var3.k.random_id;
                                if (j6 != 0) {
                                    jv6Var10.k(j6, qh7Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (yocVar.v(j3)) {
                        yocVar.e(j3);
                    }
                    if (z2) {
                        j = 0;
                        cq7Var.J(dialog, null, 0L);
                        if (!e41.a) {
                        }
                        i3 = i + 1;
                        znaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        jv6Var7 = jv6Var;
                        jv6Var8 = jv6Var2;
                        sparseIntArray2 = sparseIntArray;
                        jv6Var9 = jv6Var4;
                    }
                } else {
                    if (z || cq7.J3(arrayList5) > cq7.J3(arrayList6)) {
                        jv6Var11.k(j3, dialog);
                        jv6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            qh7 qh7Var5 = (qh7) arrayList6.get(i15);
                            if (qh7Var5 != null && qh7Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(qh7Var5.i1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                qh7 qh7Var6 = (qh7) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    qh7 qh7Var7 = (qh7) arrayList6.get(i17);
                                    if (qh7Var7 != null && qh7Var7.i1() == qh7Var6.i1()) {
                                        qh7Var6.Z = qh7Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (qh7Var6 != null && qh7Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(qh7Var6.i1(), qh7Var6);
                                    cq7Var.R = Math.min(cq7Var.R, qh7Var6.k.date);
                                    long j7 = qh7Var6.k.random_id;
                                    if (j7 != 0) {
                                        jv6Var10.k(j7, qh7Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((qh7) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                jv6Var10.l(j8);
                            }
                        }
                        if (yocVar.v(j3)) {
                            yocVar.e(j3);
                        }
                    }
                    jv6Var4 = jv6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            znaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            jv6Var7 = jv6Var;
            jv6Var8 = jv6Var2;
            sparseIntArray2 = sparseIntArray;
            jv6Var9 = jv6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = jv6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) jv6Var11.n(i19);
            if (cq7Var.z0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        cq7Var.n5(null);
        cq7Var.getNotificationCenter().k(v28.r, new Object[0]);
        cq7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04c3 A[Catch: all -> 0x04c9, TRY_LEAVE, TryCatch #6 {all -> 0x04c9, blocks: (B:211:0x04bb, B:213:0x04c3), top: B:210:0x04bb }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0556  */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r7v30 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        File file;
        boolean z;
        boolean E;
        boolean z2;
        String str;
        ?? r7;
        String str2;
        String str3;
        Bitmap bitmap;
        char c;
        byte b = 4;
        char c2 = '\b';
        byte b2 = 3;
        byte b3 = 5;
        byte b4 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                epa epaVar = (epa) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.e;
                wx1 wx1Var = (wx1) this.f;
                String str4 = (String) this.h;
                boolean z3 = this.b;
                if (tLObject == null) {
                    el.n0(wx1Var, str4, false, z3);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    f68.b(false, epaVar.currentAccount, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    f68.b(false, epaVar.currentAccount, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        el.n0(wx1Var, str4, false, z3);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                nm1 nm1Var = (nm1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z4 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                        k31.u(nm1Var.getContext(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject2).url);
                        if (z4) {
                            nm1Var.I(true);
                        }
                    }
                    nm1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(nm1Var.r0).sendRequest(new TLMethod_account_getPassword(), new am1((Object) nm1Var, (Object) twoStepVerificationActivity, z4, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    b61.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.B0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = uo6.M0(2131751220, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = d7c.d5;
                f8c.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((uo6.a0 ? 5 : 3) | 48);
                textView.setText(cn.W2(uo6.M0(2131742210, null)));
                linearLayout.addView(textView, eff.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(uo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), uo6.a0 ? 0 : cn.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                f8c.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                f8c.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((uo6.a0 ? 5 : 3) | 48);
                textView2.setText(cn.W2(uo6.M0(2131751223, null)));
                if (uo6.a0) {
                    linearLayout2.addView(textView2, eff.o(-1, -2));
                    linearLayout2.addView(imageView, eff.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, eff.o(-2, -2));
                    linearLayout2.addView(textView2, eff.o(-1, -2));
                }
                LinearLayout m = pl4.m(activity, 0);
                linearLayout.addView(m, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(uo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), uo6.a0 ? 0 : cn.M(11.0f), 0);
                f8c.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                f8c.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((uo6.a0 ? 5 : 3) | 48);
                textView3.setText(cn.W2(uo6.M0(2131751222, null)));
                if (uo6.a0) {
                    m.addView(textView3, eff.o(-1, -2));
                    i = 5;
                    m.addView(imageView2, eff.r(-2, -2, 5));
                } else {
                    i = 5;
                    m.addView(imageView2, eff.o(-2, -2));
                    m.addView(textView3, eff.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(uo6.M0(2131751214, null), new rl1(nm1Var));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    f8c.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    hd9.p(textView4, (uo6.a0 ? i : 3) | 48, null, 2131751221);
                    linearLayout.addView(textView4, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(uo6.M0(2131747396, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((wx1) this.f).g9((dg2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                wx1 wx1Var2 = (wx1) this.f;
                ef efVar = (ef) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z5 = this.b;
                qh7 qh7Var = (qh7) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    efVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z5) {
                    wx1Var2.createArticleViewer(false).L(qh7Var, tL_webPage, null, null);
                    return;
                }
                try {
                    cn.v2(qh7Var, wx1Var2.getParentActivity(), wx1Var2.Ma, false);
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    wx1Var2.L4(qh7Var);
                    return;
                }
            case 5:
                ud2 ud2Var = (ud2) this.c;
                TLMethod_channels_toggleUsername tLMethod_channels_toggleUsername = (TLMethod_channels_toggleUsername) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.f;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                wd2 wd2Var = ud2Var.a;
                xd2 xd2Var = wd2Var.l3;
                xd2Var.T.remove(tLMethod_channels_toggleUsername.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    wd2Var.I1(tL_username, !z6, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    wd2Var.I1(tL_username, z6, true);
                    xd2Var.i0();
                } else {
                    cn.g3(new jn7((Object) ud2Var, (Object) tL_username, z6, (byte) 14));
                }
                xd2Var.getMessagesController().O5(tL_username.username, xd2Var.b0, tL_username.active);
                return;
            case 6:
                h03 h03Var = (h03) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z7) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User b22 = h03Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (b22 != null && !TextUtils.isEmpty(b22.phone)) {
                            String str5 = b22.phone;
                            e03 e03Var = (e03) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (e03Var == null) {
                                String a = e03.a(b22.first_name, b22.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(b22);
                            } else if (e03Var.m == null) {
                                e03Var.m = b22;
                            }
                        }
                    }
                }
                Collator u = h03.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new iq0(u, b2));
                }
                Collections.sort(arrayList2, new iq0(u, b));
                cn.g3(new uz2(h03Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                h63 h63Var = (h63) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                d81 d81Var = (d81) this.e;
                boolean z8 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            k09.v(h63Var.H, h63Var.K0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    cq7.w1(h63Var.a).p4(groupcall.users, false);
                    cq7.w1(h63Var.a).i4(groupcall.chats, false);
                    if (LaunchActivity.N1 == null) {
                        h63Var.W1 = false;
                        d81Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    h63Var.dismiss();
                    t6d.g(LaunchActivity.N1, h63Var.a, tL_inputGroupCall, z8, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                cq7.w1(h63Var.a).p4(updates.users, false);
                cq7.w1(h63Var.a).i4(updates.chats, false);
                ArrayList z0 = cq7.z0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = z0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = z0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.b(new yz2((Object) h63Var, (Object) updates, (byte) 10));
                if (groupCall2 == null || LaunchActivity.N1 == null) {
                    h63Var.W1 = false;
                    d81Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                h63Var.dismiss();
                t6d.g(LaunchActivity.N1, h63Var.a, tL_inputGroupCall2, z8, groupCall2, hashSet);
                return;
            case 8:
                ((n94) this.c).I((vx4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                wj4 wj4Var = (wj4) this.c;
                File file2 = (File) this.d;
                File file3 = (File) this.e;
                File file4 = (File) this.f;
                File file5 = (File) this.h;
                boolean z9 = this.b;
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
                    if (wj4Var.b1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            mk4.q(gZIPInputStream, wj4Var.L0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = wj4Var.L0;
                            try {
                                wj4Var.b1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                z = false;
                                wj4Var.b1 = z;
                                if (wj4Var.b1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = cn.a;
                                rk4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (e41.a) {
                                    rk4.d("unable to ungzip temp = " + file5 + " to final = " + wj4Var.M0);
                                }
                                file5 = file;
                                if (wj4Var.b1) {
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
                    if (wj4Var.b1) {
                        Utilities.d.b(new mj4(wj4Var, b3));
                        return;
                    }
                    if (wj4Var.q0 instanceof TLRPC.TL_theme) {
                        try {
                            E = cn.E(file5, wj4Var.M0);
                        } catch (Exception e2) {
                            rk4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new rj4(wj4Var, z9, b4));
                            return;
                        }
                    } else {
                        try {
                            if (wj4Var.d1 != null) {
                                synchronized (wj4.n1) {
                                    try {
                                        wj4Var.M0 = new File(wj4Var.U0, wj4Var.t);
                                        int i6 = 1;
                                        while (wj4Var.M0.exists()) {
                                            int lastIndexOf = wj4Var.t.lastIndexOf(46);
                                            wj4Var.M0 = new File(wj4Var.U0, lastIndexOf > 0 ? wj4Var.t.substring(0, lastIndexOf) + " (" + i6 + ")" + wj4Var.t.substring(lastIndexOf) : wj4Var.t + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            E = file5.renameTo(wj4Var.M0);
                        } catch (Exception e3) {
                            rk4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = cn.E(file5, wj4Var.M0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    rk4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new rj4(wj4Var, z9, b4));
                            return;
                        }
                    }
                    z2 = E;
                    if (!z2 && wj4Var.n0 == 3) {
                        z2 = cn.E(file5, wj4Var.M0);
                        if (z2) {
                            wj4Var.M0.delete();
                        }
                    }
                    if (z2) {
                        wj4Var.P0 = true;
                        if (wj4Var.d1 != null && wj4Var.M0.exists()) {
                            kk4 kk4Var = wj4Var.h0;
                            zz zzVar = wj4Var.d1;
                            File file6 = wj4Var.M0;
                            zk4 zk4Var = kk4Var.e.d;
                            long j = zzVar.b;
                            int i7 = zzVar.c;
                            byte b5 = zzVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            zk4Var.getClass();
                            zk4Var.i(new wk4(zk4Var, j, i7, b5, file7, 0));
                        }
                    } else {
                        if (e41.a) {
                            rk4.d("unable to rename temp = " + file5 + " to final = " + wj4Var.M0 + " retry = " + wj4Var.n0);
                        }
                        int i8 = wj4Var.n0 + 1;
                        wj4Var.n0 = i8;
                        if (i8 < 3) {
                            wj4Var.Z = (byte) 1;
                            Utilities.d.c(new rj4(wj4Var, z9, (byte) 0), 200L);
                            return;
                        } else {
                            wj4Var.M0 = file5;
                            wj4Var.P0 = false;
                        }
                    }
                }
                Utilities.d.b(new rj4(wj4Var, z9, b4));
                return;
            case 10:
                ad7 ad7Var = (ad7) this.c;
                Pair pair = (Pair) this.d;
                ad7Var.b.i.x(((Integer) pair.first).intValue(), (qc7) pair.second, (on6) this.e, (h67) this.f, (IOException) this.h, this.b);
                return;
            case 11:
                a();
                return;
            case 12:
                String str6 = (String) this.h;
                String str7 = (String) this.c;
                boolean z10 = this.b;
                HashSet hashSet2 = (HashSet) this.d;
                c8 c8Var = (c8) this.e;
                z6c z6cVar = (z6c) this.f;
                if (!TextUtils.equals(str6, str7) && (!z10 || !hashSet2.contains(str6))) {
                    b4 = 0;
                }
                c8Var.setRightIcon(b4 != 0 ? R.drawable.news_menu_check : 0);
                if (b4 != 0 && c8Var.getRightIcon() != null) {
                    c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.A6, z6cVar), PorterDuff.Mode.SRC_IN));
                }
                c8Var.setPadding(cn.M(16.0f), 0, cn.M(15.0f), 0);
                return;
            case 13:
                d18 d18Var = (d18) this.c;
                tj6 tj6Var = (tj6) this.d;
                boolean z11 = this.b;
                String str8 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (d18Var.a.getParentActivity() != null) {
                    d76 L = d76.L(d18Var.a, tj6Var);
                    qba e4 = d18Var.e(L);
                    if (z11 && d18Var.a().r4.B0.f) {
                        str = null;
                        r7 = 0;
                        L.b(R.drawable.ic_gram, uo6.M0(2131742439, null), new y08(d18Var, str8, b), false);
                    } else {
                        str = null;
                        r7 = 0;
                    }
                    L.b(R.drawable.msg_copy, uo6.M0(2131742595, str), new a18(d18Var, e4, str8, r7), r7);
                    if (z11) {
                        L.b(R.drawable.msg_search, uo6.M0(2131742309, str), new y08(d18Var, str8, b3), r7);
                        L.k();
                        if (userArr[r7] != null) {
                            L.j(d18Var.a.getCurrentAccount(), userArr[r7].id, new wq7(d18Var, userArr, (byte) 26));
                        } else {
                            L.p(13, -1, uo6.M0(2131742642, null));
                        }
                    }
                    d18Var.h(e4, L, tj6Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                byte b6 = 16;
                ndb ndbVar = (ndb) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                tg5 tg5Var = (tg5) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z12 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = ndbVar.R1;
                if (ndbVar.getContext() != null) {
                    if (tL_error4 != null && tg5Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        tg5Var.a(Boolean.TRUE);
                        return;
                    }
                    if (tg5Var != null) {
                        tg5Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        ndbVar.P1(tL_error4, twoStepVerificationActivity2, z12);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.B0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof TL_stars.starGiftWithdrawalUrl) {
                        k31.w(ndbVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            b61.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique A1 = ndbVar.A1();
                    c F = c.F(ndbVar.a);
                    if (A1 != null) {
                        str2 = A1.gift_address;
                        str3 = A1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    rd5 rd5Var = F.C;
                    cn.r(rd5Var);
                    F.z = str2;
                    F.A = str3;
                    F.B = 0;
                    F.D().d();
                    F.J().h();
                    F.O();
                    int i9 = F.B;
                    long[] jArr = c.V;
                    if (i9 < 7) {
                        F.B = i9 + 1;
                        cn.h3(rd5Var, jArr[i9]);
                    }
                    long e5 = yuc.h(ndbVar.a).e();
                    zfb.v(ndbVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        zfb.v(ndbVar.a, false).M(j2);
                    }
                    if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
                        b98.z(ndbVar.a, A1.slug, true, null);
                        cn.g3(new pxa((Object) new ebb((byte) 1), (Object) A1.getDocument(), (Object) uo6.M0(2131749979, null), b6));
                    }
                    ndbVar.dismiss();
                    return;
                }
                return;
            default:
                cfd cfdVar = (cfd) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z13 = this.b;
                ov3 ov3Var = ehd.a;
                int i10 = 0;
                while (true) {
                    int i11 = v28.J4;
                    if (i10 >= 288) {
                        int i12 = 0;
                        while (i12 < 288) {
                            for (int i13 = i2; i13 < 288; i13++) {
                                iArr4[i13] = iArr3[(i13 * v28.K4) + i12];
                            }
                            int i14 = i2;
                            while (i14 < 288) {
                                int min = Math.min(i11, i14 + 8);
                                int i15 = 128;
                                for (int max = Math.max(i2, i14 - 8); max <= min; max++) {
                                    int i16 = iArr4[max];
                                    if (i16 < 8) {
                                        int i17 = max - i14;
                                        int i18 = (i17 * i17) + (i16 * i16);
                                        if (i18 < i15) {
                                            i15 = i18;
                                        }
                                    }
                                }
                                iArr3[(i14 * v28.K4) + i12] = ehd.b[i15];
                                i14++;
                                i11 = v28.J4;
                                i2 = 0;
                            }
                            i12++;
                            i11 = v28.J4;
                            i2 = 0;
                        }
                        int i19 = 0;
                        while (i19 < 82944) {
                            int i20 = iArr[i19];
                            int i21 = i20 >>> 24;
                            int max2 = Math.max(iArr3[i19], i21);
                            if (i21 != 255) {
                                if (i21 == 0) {
                                    i20 = 16777215 | (max2 << 24);
                                } else {
                                    int i22 = ((255 - i21) * max2) / v28.d4;
                                    int i23 = i21 + i22;
                                    int i24 = ((i20 >> 16) & v28.d4) * i21;
                                    int i25 = i22 * v28.d4;
                                    c = c2;
                                    i20 = ((((i20 & v28.d4) * i21) + i25) / i23) | (i23 << 24) | (((i24 + i25) / i23) << 16) | ((((((i20 >> 8) & v28.d4) * i21) + i25) / i23) << 8);
                                    iArr2[i19] = i20;
                                    i19++;
                                    c2 = c;
                                }
                            }
                            c = c2;
                            iArr2[i19] = i20;
                            i19++;
                            c2 = c;
                        }
                        if (z13) {
                            int i26 = 0;
                            for (int i27 = 0; i27 < 82944; i27 += 7) {
                                if ((iArr2[i27] >>> 24) > 0) {
                                    i26++;
                                }
                            }
                            if (i26 > 592) {
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, v28.K4, v28.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(v28.F2, v28.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                cn.g3(new l1d(cfdVar, iArr2, bitmap, (byte) 18));
                                return;
                            }
                        }
                        bitmap = null;
                        cn.g3(new l1d(cfdVar, iArr2, bitmap, (byte) 18));
                        return;
                    }
                    int i28 = i10 * v28.K4;
                    int i29 = 8;
                    for (int i30 = 0; i30 < 288; i30++) {
                        int i31 = i28 + i30;
                        i29 = (iArr[i31] >>> 24) >= 128 ? 0 : Math.min(i29 + 1, 8);
                        iArr3[i31] = i29;
                    }
                    int i32 = 8;
                    while (i11 >= 0) {
                        int i33 = i28 + i11;
                        i32 = iArr3[i33] == 0 ? 0 : Math.min(i32 + 1, 8);
                        if (i32 < iArr3[i33]) {
                            iArr3[i33] = i32;
                        }
                        i11--;
                    }
                    i10++;
                }
        }
    }

    public /* synthetic */ zna(wx1 wx1Var, ef efVar, boolean[] zArr, boolean z, qh7 qh7Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = wx1Var;
        this.c = efVar;
        this.d = zArr;
        this.b = z;
        this.e = qh7Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ zna(wx1 wx1Var, dg2 dg2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = wx1Var;
        this.c = dg2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ zna(ud2 ud2Var, TLMethod_channels_toggleUsername tLMethod_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = ud2Var;
        this.e = tLMethod_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ zna(h03 h03Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = h03Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ zna(h63 h63Var, TLObject tLObject, d81 d81Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = h63Var;
        this.d = tLObject;
        this.e = d81Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ zna(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ zna(d18 d18Var, tj6 tj6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = d18Var;
        this.d = tj6Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ zna(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ zna(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ zna(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, z6c z6cVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = z6cVar;
    }
}
