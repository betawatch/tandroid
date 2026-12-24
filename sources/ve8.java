// default package

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.car.app.FailureResponse;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.e;
import com.google.android.gms.tasks.OnSuccessListener;
import j$.util.DesugarCollections;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_resetAuthorization;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ve8 implements NativeLifecycleLock.NativeCallable, cn7, im3, bl9, a62, vd, u2a, bkc, lob, ku5, y0d, vm7, l11, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ve8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // im3
    public final boolean H() {
        byte b = this.a;
        return false;
    }

    @Override // cn7
    public final void a(String str) {
        qg8 qg8Var = (qg8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        n83 n83Var = (n83) this.d;
        vg8 vg8Var = qg8Var.x;
        vg8Var.getStoriesController().q(vg8Var.c1, str, new dv7((Object) qg8Var, (Object) storyItem, (Object) n83Var, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // u2a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        w2a w2aVar;
        kl6 kl6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        kl6 kl6Var2 = kl6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                w2a w2aVar2 = (w2a) obj4;
                ab0 ab0Var = (ab0) obj3;
                i64 i64Var = ab0Var.c;
                String str = ab0Var.a;
                cc0 cc0Var = (cc0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = w2aVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * w2aVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                bb0 bb0Var = w2aVar2.d;
                if (simpleQueryForLong >= bb0Var.a) {
                    w2aVar2.f(1L, kl6Var2, str);
                    return -1L;
                }
                Long b2 = w2a.b(sQLiteDatabase, cc0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", cc0Var.a);
                    contentValues.put("priority", Integer.valueOf(gx8.a(cc0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = cc0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = bb0Var.e;
                byte[] bArr2 = i64Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(ab0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(ab0Var.e));
                contentValues2.put("payload_encoding", i64Var.a.a);
                contentValues2.put("code", ab0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", ab0Var.g);
                contentValues2.put("pseudonymous_id", ab0Var.h);
                contentValues2.put("experiment_ids_clear_blob", ab0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", ab0Var.j);
                long insert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int ceil = (int) Math.ceil(bArr2.length / i8);
                    for (int i9 = 1; i9 <= ceil; i9++) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr2, (i9 - 1) * i8, Math.min(i9 * i8, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(insert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i9));
                        contentValues3.put("bytes", copyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(ab0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                w2a w2aVar3 = (w2a) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                cc0 cc0Var2 = (cc0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    za0 za0Var = new za0();
                    za0Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        hed.f("Null transportName");
                        return null;
                    }
                    za0Var.a = string;
                    za0Var.f = Long.valueOf(cursor2.getLong(i5));
                    za0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        za0Var.e = new i64(string2 == null ? w2a.f : new m64(string2), cursor2.getBlob(5));
                        w2aVar = w2aVar3;
                    } else {
                        String string3 = cursor2.getString(4);
                        m64 m64Var = string3 == null ? w2a.f : new m64(string3);
                        Cursor query = w2aVar3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int i11 = 0;
                            while (query.moveToNext()) {
                                byte[] blob = query.getBlob(0);
                                arrayList2.add(blob);
                                i11 += blob.length;
                            }
                            byte[] bArr3 = new byte[i11];
                            int i12 = 0;
                            int i13 = 0;
                            while (i12 < arrayList2.size()) {
                                byte[] bArr4 = (byte[]) arrayList2.get(i12);
                                w2a w2aVar4 = w2aVar3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    w2aVar3 = w2aVar4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            w2aVar = w2aVar3;
                            query.close();
                            za0Var.e = new i64(m64Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        za0Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        za0Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        za0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        za0Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        za0Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new pb0(j, cc0Var2, za0Var.b()));
                    w2aVar3 = w2aVar;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                w2a w2aVar5 = (w2a) obj4;
                HashMap hashMap = (HashMap) obj3;
                xcd xcdVar = (xcd) obj2;
                ArrayList arrayList3 = (ArrayList) xcdVar.b;
                Cursor cursor3 = (Cursor) obj;
                w2aVar5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    kl6 kl6Var3 = kl6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            kl6Var3 = kl6.c;
                        } else if (i14 == 2) {
                            kl6Var = kl6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new ll6(j2, kl6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            kl6Var3 = kl6.e;
                        } else if (i14 == i3) {
                            kl6Var3 = kl6.f;
                        } else if (i14 == i2) {
                            kl6Var3 = kl6.h;
                        } else if (i14 == i) {
                            kl6Var3 = kl6.n;
                        } else {
                            f7f.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    kl6Var = kl6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new ll6(j22, kl6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = nl6.c;
                    arrayList3.add(new nl6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long d = w2aVar5.b.d();
                SQLiteDatabase a = w2aVar5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        t4c t4cVar = new t4c(rawQuery.getLong(0), d);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        xcdVar.a = t4cVar;
                        xcdVar.c = new i65(new ygb(w2aVar5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * w2aVar5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), bb0.f.a));
                        xcdVar.d = (String) w2aVar5.e.get();
                        return new sl2((t4c) xcdVar.a, DesugarCollections.unmodifiableList(arrayList3), (i65) xcdVar.c, (String) xcdVar.d);
                    } catch (Throwable th3) {
                        rawQuery.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    a.endTransaction();
                    throw th4;
                }
        }
    }

    @Override // a62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        sr9 sr9Var = (sr9) this.b;
        vl0 vl0Var = (vl0) this.c;
        u22 u22Var = (u22) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        wr9 wr9Var = sr9Var.Q.R3;
        if (wr9Var != null) {
            wr9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) vl0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        wr9 wr9Var2 = sr9Var.Q.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        u22Var.V(true);
        sr9Var.Q.post(new xq9(sr9Var, vl0Var, (byte) 0));
    }

    @Override // y0d
    public final void c(z0d z0dVar) {
        hyc hycVar = (hyc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        a1d a1dVar = (a1d) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            bm.r(hycVar.S0);
            hycVar.R0 = false;
            if (hycVar.w0.isTouchExplorationEnabled()) {
                z0dVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? wi6.M0(2131754726, null) : wi6.M0(2131754725, null));
            }
            a1dVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // bl9
    public final void call() {
        n41 n41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    n41Var = null;
                } else {
                    try {
                        n41Var = new n41(obj2);
                    } catch (a51 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(n41Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new n41(new FailureResponse((Exception) obj2)));
                    break;
                } catch (a51 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // bkc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((yca) this.b).U0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // lob
    public final void m(Canvas canvas, RectF rectF, float f) {
        nua nuaVar = (nua) this.b;
        ih9 ih9Var = (ih9) this.c;
        int[] iArr = (int[]) this.d;
        nuaVar.d(canvas, rectF, f);
        nuaVar.g(canvas, rectF, f);
        if (nuaVar.h) {
            nuaVar.c(canvas, rectF, f);
        } else {
            nuaVar.f(canvas, rectF, f);
        }
        if (ih9Var != null && ih9Var.b0 && ih9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            ih9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // l11
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((ze2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ko2 ko2Var = (ko2) this.b;
        l61 l61Var = (l61) this.c;
        int[] iArr = (int[]) this.d;
        zf4.b("wear-auth: /answer delivered to " + ((String) ko2Var.e));
        int i = 0;
        l61Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) ko2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            k0c resourceProvider = T != null ? T.getResourceProvider() : null;
            ry0 ry0Var = xad.c;
            if (ry0Var != null) {
                ry0Var.dismiss();
                xad.c = null;
            }
            ry0 g = nu9.g(1, resourceProvider, context, false);
            wad wadVar = new wad(context);
            g.N = wadVar;
            LinearLayout i3 = nu9.i(context, 1);
            wadVar.addView(i3, n6f.e(-1, -1, xw7.D1));
            TextView b = sef.b(context, 20.0f, p0c.d5, true, resourceProvider);
            nu9.q(b, 17, null, 2131742321);
            i3.addView(b, n6f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                oy3 f = sy3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                xw7.i(imageView);
                int M = bm.M(80.0f);
                int i4 = p0c.xi;
                ShapeDrawable I = p0c.I(M, p0c.p1(0.15f, p0c.u0(i4, resourceProvider)));
                n1c K = r1c.K(0.15f, i4);
                imageView.setBackground(I);
                r1c.j(imageView, I, K, null, resourceProvider);
                linearLayout.addView(imageView, n6f.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            i3.addView(linearLayout, n6f.t(-2, -2, 49, 32, 12, 32, 12));
            l61 i5 = m0c.i(24, resourceProvider, context, true);
            i5.setText(wi6.M0(2131742320, null));
            i3.addView(i5, n6f.t(-1, 48, 7, 12, 12, 12, 8));
            int i6 = p0c.U6;
            g.q0(i6);
            g.H(i6);
            xad.c = g;
            g.show();
            i5.setOnClickListener(new ue((Object) i5, i2, (Object) g, (byte) 23));
        }
    }

    @Override // vm7
    public final void p(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        syc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        long j;
        int i3;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList2 = (ArrayList) obj2;
                zv1 zv1Var = (zv1) obj;
                PhotoViewer photoViewer = ((pl8) obj3).b;
                if (arrayList.size() > 1 || ((dn7) arrayList.get(0)).a == znc.h(photoViewer.U).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((dn7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            pia.B(photoViewer.U).q0(nia.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        pia.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    om3Var.finishFragment();
                    if (zv1Var != null) {
                        zv1Var.h6();
                        UndoView undoView = zv1Var.O3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((dn7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    dn7 dn7Var = (dn7) arrayList.get(0);
                    long j3 = dn7Var.a;
                    Bundle j4 = xu2.j("scrollToTopOnResume", true);
                    if (qi3.B(j3)) {
                        j4.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (qi3.D(j3)) {
                        j4.putLong("user_id", j3);
                    } else {
                        j4.putLong("chat_id", -j3);
                    }
                    zv1 zv1Var2 = new zv1(j4);
                    if (dn7Var.b != 0) {
                        ps4.a(zv1Var2, dn7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).v0(zv1Var2, true, false)) {
                        zv1Var2.ec(arrayList2);
                        break;
                    } else {
                        om3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                t19 t19Var = (t19) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                om3 om3Var2 = (om3) obj;
                long j5 = ((dn7) arrayList.get(0)).a;
                ProfileActivity profileActivity = t19Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(-j5));
                if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = wi6.M0(2131754456, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    deVar.U = bm.W2(wi6.a0("AddMembersAlertNamesText", null, 2131754392, moc.r(user), M0 == null ? "" : M0.title));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    alertDialog$Builder.j(wi6.M0(2131754456, null), new cp1((Object) t19Var, j5, (org.telegram.ui.ActionBar.e) om3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(deVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(M0, user, new ut0((Object) t19Var, j5, (Object) om3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                o6b o6bVar = (o6b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                om3 om3Var3 = (om3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j6 = ((dn7) arrayList.get(0)).a;
                    Long l = (Long) hh2.e(o6bVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l != null ? l.longValue() : 0L;
                    if (longValue != 0 && longValue != j6) {
                        dk.k0(o6bVar.getContext(), o6bVar.H0, o6bVar.a, tL_starGiftUnique, longValue, new zb9((Object) o6bVar, j6, (Object) tL_starGiftUnique, (Object) om3Var3, (byte) 4));
                        break;
                    } else {
                        hh2.e(o6bVar.a).q(j6, new w1c(null, tL_starGiftUnique.slug), null, true);
                        om3Var3.presentFragment(zv1.fa(j6), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // im3
    public final boolean t(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vd
    public final void u(de deVar, int i) {
        int i2;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                pt9 pt9Var = (pt9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (pt9Var.a) {
                        case 0:
                            et9 et9Var = pt9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            et9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            et9 et9Var2 = pt9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            et9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                ama amaVar = (ama) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TLMethod_account_resetAuthorization tLMethod_account_resetAuthorization = new TLMethod_account_resetAuthorization();
                tLMethod_account_resetAuthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) amaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_resetAuthorization, new ze7(amaVar, tL_authorization, (byte) 25));
                ((ika) obj3).d.dismiss();
                break;
            case 13:
                kua kuaVar = (kua) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((lhb) obj2).F(arrayList);
                j41.b0(kuaVar.h1).Q(R.raw.ic_delete, 36, wi6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                kuaVar.E(false);
                break;
            case 16:
                ((bmb) obj3).C0((zlb) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (p0c.i0(((g0) obj2).d, (n0c) obj, true)) {
                    p0c.r1(false, false);
                    p0c.J1(p0c.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                h7d h7dVar = (h7d) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                qb8.a(cVar.a, new vb((byte) 7), null, null, null, new xp0(cVar, new a7d(h7dVar, (h7dVar.getParentLayout() == null || h7dVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) h7dVar.getParentLayout().getFragmentStack().get(h7dVar.getParentLayout().getFragmentStack().size() - 2), b2), (byte) 4), false, true, new b64((mn4) null, (m85) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                r11 h = deVar.h(i, true, true);
                h.d();
                e7d e7dVar = new e7d((h7d) obj3, h, objArr == true ? 1 : 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new p((Object) cVar2, (Object) e7dVar, obj, (byte) 18));
                break;
            default:
                e8d e8dVar = (e8d) obj3;
                m52 m52Var = (m52) obj2;
                dj2 dj2Var = (dj2) obj;
                e8dVar.getClass();
                if (m52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = m52Var.getText().toString().trim();
                    e8dVar.h0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    e8dVar.i0 = !dj2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(e8dVar.h0);
                    TextView textView = e8dVar.Q;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(e8dVar.h0);
                        e8dVar.Q.setVisibility(0);
                    }
                    e8dVar.F0();
                    deVar.dismiss();
                    e8dVar.t0();
                    break;
                } else {
                    int i3 = -e8dVar.p0;
                    e8dVar.p0 = i3;
                    bm.E3(i3, m52Var, null);
                    break;
                }
        }
    }

    @Override // ku5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        v3c v3cVar = (v3c) this.b;
        ug2 ug2Var = (ug2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        iu5 o = imageReceiver.o();
        if (!z || o == null || (bitmap = o.c) == null) {
            return;
        }
        Drawable drawable = ug2Var.b;
        if (drawable instanceof cp7) {
            cp7 cp7Var = (cp7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            cp7Var.v((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, v3c.f(bitmap));
            cp7Var.w(v3cVar.M);
            v3cVar.invalidate();
        }
    }

    public /* synthetic */ ve8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // ku5
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override // ku5
    public final void G(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
