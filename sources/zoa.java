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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class zoa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ zoa(p94 p94Var, xx4 xx4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = p94Var;
        this.e = xx4Var;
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
        mv6 mv6Var;
        mv6 mv6Var2;
        SparseIntArray sparseIntArray;
        mv6 mv6Var3;
        boolean z;
        int i;
        mv6 mv6Var4;
        ArrayList arrayList2;
        int i2;
        mv6 mv6Var5;
        long j;
        mv6 mv6Var6;
        zoa zoaVar = this;
        pq7 pq7Var = (pq7) zoaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) zoaVar.d;
        mv6 mv6Var7 = (mv6) zoaVar.e;
        mv6 mv6Var8 = (mv6) zoaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) zoaVar.h;
        ArrayList arrayList3 = pq7Var.y;
        SparseIntArray sparseIntArray2 = pq7Var.X1;
        mv6 mv6Var9 = pq7Var.X;
        mv6 mv6Var10 = pq7Var.Y;
        SparseArray sparseArray = pq7Var.a0;
        hqc hqcVar = pq7Var.o4;
        mv6 mv6Var11 = pq7Var.W;
        Long l = 0L;
        long j2 = 0;
        pq7Var.o4(tL_messages_dialogs.users, true);
        pq7Var.h4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < mv6Var7.m()) {
            Long l2 = l;
            long j3 = mv6Var7.j(i3);
            if (g41.a) {
                longSparseIntArray = longSparseIntArray2;
                tk4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) mv6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) mv6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) mv6Var8.f(dialog.id);
            boolean z2 = zoaVar.b;
            if (dialog2 == null) {
                if (g41.a) {
                    tk4.b("processDialogsUpdate dialog null");
                }
                mv6Var = mv6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                mv6Var11.k(j3, dialog);
                mv6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    mv6Var2 = mv6Var8;
                    if (z2) {
                        pq7Var.J(dialog, null, j2);
                    }
                    if (g41.a) {
                        tk4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        fi7 fi7Var = (fi7) arrayList5.get(i4);
                        if (fi7Var != null) {
                            mv6Var6 = mv6Var8;
                            if (fi7Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(fi7Var.i1(), fi7Var);
                                pq7Var.R = Math.min(pq7Var.R, fi7Var.k.date);
                                long j4 = fi7Var.k.random_id;
                                if (j4 != j2) {
                                    mv6Var10.k(j4, fi7Var);
                                }
                            }
                        } else {
                            mv6Var6 = mv6Var8;
                        }
                        i4++;
                        mv6Var8 = mv6Var6;
                    }
                    mv6Var2 = mv6Var8;
                    if (g41.a) {
                        tk4.b("processDialogsUpdate new message not null");
                    }
                }
                if (hqcVar.v(j3)) {
                    hqcVar.e(j3);
                }
                sparseIntArray = sparseIntArray2;
                mv6Var4 = mv6Var9;
                i = i3;
            } else {
                mv6Var = mv6Var7;
                mv6Var2 = mv6Var8;
                if (g41.a) {
                    tk4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    mv6 mv6Var12 = mv6Var9;
                    if (pq7Var.s0.contains(Long.valueOf(dialog2.id))) {
                        mv6Var3 = mv6Var12;
                        pq7Var.getNotificationCenter().k(j38.g1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        mv6Var3 = mv6Var12;
                    }
                } else {
                    mv6Var3 = mv6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    pq7Var.getNotificationCenter().k(j38.h5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    pq7Var.getNotificationCenter().k(j38.i5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                mv6 mv6Var13 = mv6Var3;
                ArrayList arrayList6 = (ArrayList) mv6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((fi7) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (g41.a) {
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
                    tk4.b(sb.toString());
                    tk4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            mv6Var4 = mv6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                pq7Var.J(dialog, null, 0L);
                                if (!g41.a) {
                                    tk4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                zoaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                mv6Var7 = mv6Var;
                                mv6Var8 = mv6Var2;
                                sparseIntArray2 = sparseIntArray;
                                mv6Var9 = mv6Var4;
                            }
                        }
                    }
                    mv6Var11.k(j3, dialog);
                    mv6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        fi7 fi7Var2 = (fi7) arrayList6.get(i12);
                        if (fi7Var2 != null) {
                            i2 = i12;
                            mv6Var5 = mv6Var13;
                            if (fi7Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(fi7Var2.i1());
                                long j5 = fi7Var2.k.random_id;
                                if (j5 != 0) {
                                    mv6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            mv6Var5 = mv6Var13;
                        }
                        i12 = i2 + 1;
                        mv6Var13 = mv6Var5;
                    }
                    mv6Var4 = mv6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            fi7 fi7Var3 = (fi7) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                fi7 fi7Var4 = (fi7) arrayList6.get(i14);
                                if (fi7Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (fi7Var4.i1() == fi7Var3.i1()) {
                                        fi7Var3.Z = fi7Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (fi7Var3 != null && fi7Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(fi7Var3.i1(), fi7Var3);
                                pq7Var.R = Math.min(pq7Var.R, fi7Var3.k.date);
                                long j6 = fi7Var3.k.random_id;
                                if (j6 != 0) {
                                    mv6Var10.k(j6, fi7Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (hqcVar.v(j3)) {
                        hqcVar.e(j3);
                    }
                    if (z2) {
                        j = 0;
                        pq7Var.J(dialog, null, 0L);
                        if (!g41.a) {
                        }
                        i3 = i + 1;
                        zoaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        mv6Var7 = mv6Var;
                        mv6Var8 = mv6Var2;
                        sparseIntArray2 = sparseIntArray;
                        mv6Var9 = mv6Var4;
                    }
                } else {
                    if (z || pq7.I3(arrayList5) > pq7.I3(arrayList6)) {
                        mv6Var11.k(j3, dialog);
                        mv6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            fi7 fi7Var5 = (fi7) arrayList6.get(i15);
                            if (fi7Var5 != null && fi7Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(fi7Var5.i1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                fi7 fi7Var6 = (fi7) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    fi7 fi7Var7 = (fi7) arrayList6.get(i17);
                                    if (fi7Var7 != null && fi7Var7.i1() == fi7Var6.i1()) {
                                        fi7Var6.Z = fi7Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (fi7Var6 != null && fi7Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(fi7Var6.i1(), fi7Var6);
                                    pq7Var.R = Math.min(pq7Var.R, fi7Var6.k.date);
                                    long j7 = fi7Var6.k.random_id;
                                    if (j7 != 0) {
                                        mv6Var10.k(j7, fi7Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((fi7) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                mv6Var10.l(j8);
                            }
                        }
                        if (hqcVar.v(j3)) {
                            hqcVar.e(j3);
                        }
                    }
                    mv6Var4 = mv6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            zoaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            mv6Var7 = mv6Var;
            mv6Var8 = mv6Var2;
            sparseIntArray2 = sparseIntArray;
            mv6Var9 = mv6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = mv6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) mv6Var11.n(i19);
            if (pq7Var.z0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        pq7Var.m5(null);
        pq7Var.getNotificationCenter().k(j38.r, new Object[0]);
        pq7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04be A[Catch: all -> 0x04c4, TRY_LEAVE, TryCatch #5 {all -> 0x04c4, blocks: (B:188:0x04b6, B:190:0x04be), top: B:187:0x04b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0551  */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r8v21 */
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
        ?? r8;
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
                eqa eqaVar = (eqa) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.e;
                yx1 yx1Var = (yx1) this.f;
                String str4 = (String) this.h;
                boolean z3 = this.b;
                if (tLObject == null) {
                    el.n0(yx1Var, str4, false, z3);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    t68.b(false, eqaVar.currentAccount, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    t68.b(false, eqaVar.currentAccount, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        el.n0(yx1Var, str4, false, z3);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                pm1 pm1Var = (pm1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z4 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                        m31.u(pm1Var.getContext(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject2).url);
                        if (z4) {
                            pm1Var.I(true);
                        }
                    }
                    pm1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(pm1Var.r0).sendRequest(new TLMethod_account_getPassword(), new cm1((Object) pm1Var, (Object) twoStepVerificationActivity, z4, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    d61.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.B0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = xo6.M0(2131751220, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = l8c.d5;
                n9c.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((xo6.a0 ? 5 : 3) | 48);
                textView.setText(cn.W2(xo6.M0(2131742207, null)));
                linearLayout.addView(textView, mgf.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(xo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), xo6.a0 ? 0 : cn.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                n9c.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                n9c.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((xo6.a0 ? 5 : 3) | 48);
                textView2.setText(cn.W2(xo6.M0(2131751223, null)));
                if (xo6.a0) {
                    linearLayout2.addView(textView2, mgf.o(-1, -2));
                    linearLayout2.addView(imageView, mgf.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, mgf.o(-2, -2));
                    linearLayout2.addView(textView2, mgf.o(-1, -2));
                }
                LinearLayout m = rl4.m(activity, 0);
                linearLayout.addView(m, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(xo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), xo6.a0 ? 0 : cn.M(11.0f), 0);
                n9c.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                n9c.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((xo6.a0 ? 5 : 3) | 48);
                textView3.setText(cn.W2(xo6.M0(2131751222, null)));
                if (xo6.a0) {
                    m.addView(textView3, mgf.o(-1, -2));
                    i = 5;
                    m.addView(imageView2, mgf.r(-2, -2, 5));
                } else {
                    i = 5;
                    m.addView(imageView2, mgf.o(-2, -2));
                    m.addView(textView3, mgf.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(xo6.M0(2131751214, null), new tl1(pm1Var));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    n9c.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    dg9.q(textView4, (xo6.a0 ? i : 3) | 48, null, 2131751221);
                    linearLayout.addView(textView4, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(xo6.M0(2131747393, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((yx1) this.f).f9((eg2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                yx1 yx1Var2 = (yx1) this.f;
                ef efVar = (ef) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z5 = this.b;
                fi7 fi7Var = (fi7) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    efVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z5) {
                    yx1Var2.createArticleViewer(false).L(fi7Var, tL_webPage, null, null);
                    return;
                }
                try {
                    cn.v2(fi7Var, yx1Var2.getParentActivity(), yx1Var2.Ma, false);
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    yx1Var2.L4(fi7Var);
                    return;
                }
            case 5:
                vd2 vd2Var = (vd2) this.c;
                TLMethod_channels_toggleUsername tLMethod_channels_toggleUsername = (TLMethod_channels_toggleUsername) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.f;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                xd2 xd2Var = vd2Var.a;
                yd2 yd2Var = xd2Var.l3;
                yd2Var.T.remove(tLMethod_channels_toggleUsername.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    xd2Var.H1(tL_username, !z6, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    xd2Var.H1(tL_username, z6, true);
                    yd2Var.i0();
                } else {
                    cn.g3(new xn7((Object) vd2Var, (Object) tL_username, z6, (byte) 14));
                }
                yd2Var.getMessagesController().N5(tL_username.username, yd2Var.b0, tL_username.active);
                return;
            case 6:
                j03 j03Var = (j03) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z7) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User a2 = j03Var.getMessagesController().a2(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (a2 != null && !TextUtils.isEmpty(a2.phone)) {
                            String str5 = a2.phone;
                            g03 g03Var = (g03) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (g03Var == null) {
                                String a = g03.a(a2.first_name, a2.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(a2);
                            } else if (g03Var.m == null) {
                                g03Var.m = a2;
                            }
                        }
                    }
                }
                Collator u = j03.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new jq0(u, b2));
                }
                Collections.sort(arrayList2, new jq0(u, b));
                cn.g3(new wz2(j03Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                j63 j63Var = (j63) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                f81 f81Var = (f81) this.e;
                boolean z8 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            j19.v(j63Var.H, j63Var.K0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    pq7.v1(j63Var.a).o4(groupcall.users, false);
                    pq7.v1(j63Var.a).h4(groupcall.chats, false);
                    if (LaunchActivity.O1 == null) {
                        j63Var.W1 = false;
                        f81Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    j63Var.dismiss();
                    d8d.g(LaunchActivity.O1, j63Var.a, tL_inputGroupCall, z8, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                pq7.v1(j63Var.a).o4(updates.users, false);
                pq7.v1(j63Var.a).h4(updates.chats, false);
                ArrayList y0 = pq7.y0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = y0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = y0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.b(new a03((Object) j63Var, (Object) updates, (byte) 10));
                if (groupCall2 == null || LaunchActivity.O1 == null) {
                    j63Var.W1 = false;
                    f81Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                j63Var.dismiss();
                d8d.g(LaunchActivity.O1, j63Var.a, tL_inputGroupCall2, z8, groupCall2, hashSet);
                return;
            case 8:
                ((p94) this.c).I((xx4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                yj4 yj4Var = (yj4) this.c;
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
                    if (yj4Var.b1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            ok4.q(gZIPInputStream, yj4Var.L0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = yj4Var.L0;
                            try {
                                yj4Var.b1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                z = false;
                                yj4Var.b1 = z;
                                if (yj4Var.b1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = cn.a;
                                tk4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (g41.a) {
                                    tk4.d("unable to ungzip temp = " + file5 + " to final = " + yj4Var.M0);
                                }
                                file5 = file;
                                if (yj4Var.b1) {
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
                    if (yj4Var.b1) {
                        Utilities.d.b(new oj4(yj4Var, b3));
                        return;
                    }
                    if (yj4Var.q0 instanceof TLRPC.TL_theme) {
                        try {
                            renameTo = cn.E(file5, yj4Var.M0);
                        } catch (Exception e2) {
                            tk4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = cn.E(file5, yj4Var.M0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    tk4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new tj4(yj4Var, z9, b4));
                            return;
                        }
                    } else {
                        try {
                            if (yj4Var.d1 != null) {
                                synchronized (yj4.n1) {
                                    try {
                                        yj4Var.M0 = new File(yj4Var.U0, yj4Var.t);
                                        int i6 = 1;
                                        while (yj4Var.M0.exists()) {
                                            int lastIndexOf = yj4Var.t.lastIndexOf(46);
                                            yj4Var.M0 = new File(yj4Var.U0, lastIndexOf > 0 ? yj4Var.t.substring(0, lastIndexOf) + " (" + i6 + ")" + yj4Var.t.substring(lastIndexOf) : yj4Var.t + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            renameTo = file5.renameTo(yj4Var.M0);
                        } catch (Exception e3) {
                            tk4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.b(new tj4(yj4Var, z9, b4));
                            return;
                        }
                    }
                    z2 = renameTo;
                    if (!z2 && yj4Var.n0 == 3) {
                        z2 = cn.E(file5, yj4Var.M0);
                        if (z2) {
                            yj4Var.M0.delete();
                        }
                    }
                    if (z2) {
                        yj4Var.P0 = true;
                        if (yj4Var.d1 != null && yj4Var.M0.exists()) {
                            mk4 mk4Var = yj4Var.h0;
                            zz zzVar = yj4Var.d1;
                            File file6 = yj4Var.M0;
                            bl4 bl4Var = mk4Var.e.d;
                            long j = zzVar.b;
                            int i7 = zzVar.c;
                            byte b5 = zzVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            bl4Var.getClass();
                            bl4Var.i(new yk4(bl4Var, j, i7, b5, file7, 0));
                        }
                    } else {
                        if (g41.a) {
                            tk4.d("unable to rename temp = " + file5 + " to final = " + yj4Var.M0 + " retry = " + yj4Var.n0);
                        }
                        int i8 = yj4Var.n0 + 1;
                        yj4Var.n0 = i8;
                        if (i8 < 3) {
                            yj4Var.Z = (byte) 1;
                            Utilities.d.c(new tj4(yj4Var, z9, (byte) 0), 200L);
                            return;
                        } else {
                            yj4Var.M0 = file5;
                            yj4Var.P0 = false;
                        }
                    }
                }
                Utilities.d.b(new tj4(yj4Var, z9, b4));
                return;
            case 10:
                pd7 pd7Var = (pd7) this.c;
                Pair pair = (Pair) this.d;
                pd7Var.b.i.x(((Integer) pair.first).intValue(), (fd7) pair.second, (rn6) this.e, (w67) this.f, (IOException) this.h, this.b);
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
                h8c h8cVar = (h8c) this.f;
                if (!TextUtils.equals(str6, str7) && (!z10 || !hashSet2.contains(str6))) {
                    b4 = 0;
                }
                c8Var.setRightIcon(b4 != 0 ? R.drawable.news_menu_check : 0);
                if (b4 != 0 && c8Var.getRightIcon() != null) {
                    c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.A6, h8cVar), PorterDuff.Mode.SRC_IN));
                }
                c8Var.setPadding(cn.M(16.0f), 0, cn.M(15.0f), 0);
                return;
            case 13:
                r18 r18Var = (r18) this.c;
                vj6 vj6Var = (vj6) this.d;
                boolean z11 = this.b;
                String str8 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (r18Var.a.getParentActivity() != null) {
                    g76 L = g76.L(r18Var.a, vj6Var);
                    qca e4 = r18Var.e(L);
                    if (z11 && r18Var.a().r4.B0.f) {
                        str = null;
                        r8 = 0;
                        L.b(R.drawable.ic_gram, xo6.M0(2131742436, null), new m18(r18Var, str8, b), false);
                    } else {
                        str = null;
                        r8 = 0;
                    }
                    L.b(R.drawable.msg_copy, xo6.M0(2131742592, str), new o18(r18Var, e4, str8, r8), r8);
                    if (z11) {
                        L.b(R.drawable.msg_search, xo6.M0(2131742306, str), new m18(r18Var, str8, b3), r8);
                        L.k();
                        if (userArr[r8] != null) {
                            L.j(r18Var.a.getCurrentAccount(), userArr[r8].id, new ar7(r18Var, userArr, (byte) 27));
                        } else {
                            L.p(13, -1, xo6.M0(2131742639, null));
                        }
                    }
                    r18Var.h(e4, L, vj6Var, characterStyle, null);
                    return;
                }
                return;
            case 14:
                meb mebVar = (meb) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                xg5 xg5Var = (xg5) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z12 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = mebVar.R1;
                if (mebVar.getContext() != null) {
                    if (tL_error4 != null && xg5Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        xg5Var.a(Boolean.TRUE);
                        return;
                    }
                    if (xg5Var != null) {
                        xg5Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        mebVar.P1(tL_error4, twoStepVerificationActivity2, z12);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.B0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof TL_stars.starGiftWithdrawalUrl) {
                        m31.w(mebVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            d61.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique A1 = mebVar.A1();
                    c F = c.F(mebVar.a);
                    if (A1 != null) {
                        str2 = A1.gift_address;
                        str3 = A1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    vd5 vd5Var = F.C;
                    cn.r(vd5Var);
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
                        cn.h3(vd5Var, jArr[i9]);
                    }
                    long e5 = hwc.h(mebVar.a).e();
                    ygb.v(mebVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        ygb.v(mebVar.a, false).M(j2);
                    }
                    if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
                        z98.z(mebVar.a, A1.slug, true, null);
                        cn.g3(new sta((Object) new ccb((byte) 1), (Object) A1.getDocument(), (Object) xo6.M0(2131749980, null), (byte) 17));
                    }
                    mebVar.dismiss();
                    return;
                }
                return;
            default:
                lgd lgdVar = (lgd) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z13 = this.b;
                qv3 qv3Var = nid.a;
                int i10 = 0;
                while (true) {
                    int i11 = j38.J4;
                    if (i10 >= 288) {
                        int i12 = 0;
                        while (i12 < 288) {
                            for (int i13 = i2; i13 < 288; i13++) {
                                iArr4[i13] = iArr3[(i13 * j38.K4) + i12];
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
                                iArr3[(i14 * j38.K4) + i12] = nid.b[i15];
                                i14++;
                                i11 = j38.J4;
                                i2 = 0;
                            }
                            i12++;
                            i11 = j38.J4;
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
                                    int i22 = ((255 - i21) * max2) / j38.d4;
                                    int i23 = i21 + i22;
                                    int i24 = ((i20 >> 16) & j38.d4) * i21;
                                    int i25 = i22 * j38.d4;
                                    c = c2;
                                    i20 = ((((i20 & j38.d4) * i21) + i25) / i23) | (i23 << 24) | (((i24 + i25) / i23) << 16) | ((((((i20 >> 8) & j38.d4) * i21) + i25) / i23) << 8);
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
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, j38.K4, j38.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(j38.F2, j38.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                cn.g3(new d0d(lgdVar, iArr2, bitmap, (byte) 21));
                                return;
                            }
                        }
                        bitmap = null;
                        cn.g3(new d0d(lgdVar, iArr2, bitmap, (byte) 21));
                        return;
                    }
                    int i28 = i10 * j38.K4;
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

    public /* synthetic */ zoa(yx1 yx1Var, ef efVar, boolean[] zArr, boolean z, fi7 fi7Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = yx1Var;
        this.c = efVar;
        this.d = zArr;
        this.b = z;
        this.e = fi7Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ zoa(yx1 yx1Var, eg2 eg2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = yx1Var;
        this.c = eg2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ zoa(vd2 vd2Var, TLMethod_channels_toggleUsername tLMethod_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = vd2Var;
        this.e = tLMethod_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ zoa(j03 j03Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = j03Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ zoa(j63 j63Var, TLObject tLObject, f81 f81Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = j63Var;
        this.d = tLObject;
        this.e = f81Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ zoa(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ zoa(r18 r18Var, vj6 vj6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = r18Var;
        this.d = vj6Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ zoa(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ zoa(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ zoa(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, h8c h8cVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = h8cVar;
    }
}
