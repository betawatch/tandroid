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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w68 implements NativeLifecycleLock.NativeCallable, lh7, vk3, wc9, s52, fe, uu9, cac, gfb, jp5, fqc, fh7, f11, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w68(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // fh7
    public final void A(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        e eVar = (e) this.c;
        aoc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override // vk3
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override // lh7
    public final void a(String str) {
        r88 r88Var = (r88) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        f73 f73Var = (f73) this.d;
        x88 x88Var = r88Var.x;
        x88Var.getStoriesController().q(x88Var.r1, str, new e88((Object) r88Var, (Object) storyItem, (Object) f73Var, (byte) 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // uu9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        wu9 wu9Var;
        bg6 bg6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        bg6 bg6Var2 = bg6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                wu9 wu9Var2 = (wu9) obj4;
                ra0 ra0Var = (ra0) obj3;
                o44 o44Var = ra0Var.c;
                String str = ra0Var.a;
                tb0 tb0Var = (tb0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = wu9Var2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * wu9Var2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                sa0 sa0Var = wu9Var2.d;
                if (simpleQueryForLong >= sa0Var.a) {
                    wu9Var2.e(1L, bg6Var2, str);
                    return -1L;
                }
                Long b2 = wu9.b(sQLiteDatabase, tb0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", tb0Var.a);
                    contentValues.put("priority", Integer.valueOf(ep8.a(tb0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = tb0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = sa0Var.e;
                byte[] bArr2 = o44Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(ra0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(ra0Var.e));
                contentValues2.put("payload_encoding", o44Var.a.a);
                contentValues2.put("code", ra0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", ra0Var.g);
                contentValues2.put("pseudonymous_id", ra0Var.h);
                contentValues2.put("experiment_ids_clear_blob", ra0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", ra0Var.j);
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
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(ra0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                wu9 wu9Var3 = (wu9) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                tb0 tb0Var2 = (tb0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    qa0 qa0Var = new qa0();
                    qa0Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        w3d.j("Null transportName");
                        return null;
                    }
                    qa0Var.a = string;
                    qa0Var.f = Long.valueOf(cursor2.getLong(i5));
                    qa0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        qa0Var.e = new o44(string2 == null ? wu9.f : new s44(string2), cursor2.getBlob(5));
                        wu9Var = wu9Var3;
                    } else {
                        String string3 = cursor2.getString(4);
                        s44 s44Var = string3 == null ? wu9.f : new s44(string3);
                        Cursor query = wu9Var3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                wu9 wu9Var4 = wu9Var3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    wu9Var3 = wu9Var4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            wu9Var = wu9Var3;
                            query.close();
                            qa0Var.e = new o44(s44Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        qa0Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        qa0Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        qa0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        qa0Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        qa0Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new gb0(j, tb0Var2, qa0Var.b()));
                    wu9Var3 = wu9Var;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                wu9 wu9Var5 = (wu9) obj4;
                HashMap hashMap = (HashMap) obj3;
                t1d t1dVar = (t1d) obj2;
                ArrayList arrayList3 = (ArrayList) t1dVar.c;
                Cursor cursor3 = (Cursor) obj;
                wu9Var5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    bg6 bg6Var3 = bg6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            bg6Var3 = bg6.c;
                        } else if (i14 == 2) {
                            bg6Var = bg6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new cg6(j2, bg6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            bg6Var3 = bg6.e;
                        } else if (i14 == i3) {
                            bg6Var3 = bg6.f;
                        } else if (i14 == i2) {
                            bg6Var3 = bg6.h;
                        } else if (i14 == i) {
                            bg6Var3 = bg6.n;
                        } else {
                            zve.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    bg6Var = bg6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new cg6(j22, bg6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = eg6.c;
                    arrayList3.add(new eg6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long e = wu9Var5.b.e();
                SQLiteDatabase a = wu9Var5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        xub xubVar = new xub(rawQuery.getLong(0), e);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        t1dVar.b = xubVar;
                        t1dVar.d = new u15(new z7b(wu9Var5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * wu9Var5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), sa0.f.a));
                        t1dVar.e = (String) wu9Var5.e.get();
                        return new pk2((xub) t1dVar.b, DesugarCollections.unmodifiableList(arrayList3), (u15) t1dVar.d, (String) t1dVar.e);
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

    @Override // s52
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        qj9 qj9Var = (qj9) this.b;
        ml0 ml0Var = (ml0) this.c;
        o22 o22Var = (o22) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        uj9 uj9Var = qj9Var.Q.R3;
        if (uj9Var != null) {
            uj9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) ml0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        uj9 uj9Var2 = qj9Var.Q.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        o22Var.a(true);
        qj9Var.Q.post(new wi9(qj9Var, ml0Var, (byte) 0));
    }

    @Override // fqc
    public final void c(gqc gqcVar) {
        pnc pncVar = (pnc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        hqc hqcVar = (hqc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            hm.r(pncVar.S0);
            pncVar.R0 = false;
            if (pncVar.w0.isTouchExplorationEnabled()) {
                gqcVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? nd6.M0(2131754726, null) : nd6.M0(2131754725, null));
            }
            hqcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // wc9
    public final void call() {
        h41 h41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    h41Var = null;
                } else {
                    try {
                        h41Var = new h41(obj2);
                    } catch (u41 e) {
                        androidx.car.app.utils.e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(h41Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new h41(new FailureResponse((Exception) obj2)));
                    break;
                } catch (u41 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // cac
    public final void i(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((u4a) this.b).Z0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // gfb
    public final void j(Canvas canvas, RectF rectF, float f) {
        dma dmaVar = (dma) this.b;
        b99 b99Var = (b99) this.c;
        int[] iArr = (int[]) this.d;
        dmaVar.c(canvas, rectF, f);
        dmaVar.f(canvas, rectF, f);
        if (dmaVar.h) {
            dmaVar.b(canvas, rectF, f);
        } else {
            dmaVar.e(canvas, rectF, f);
        }
        if (b99Var != null && b99Var.b0 && b99Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            b99Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // f11
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((be2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        hn2 hn2Var = (hn2) this.b;
        c61 c61Var = (c61) this.c;
        int[] iArr = (int[]) this.d;
        fd4.b("wear-auth: /answer delivered to " + ((String) hn2Var.e));
        int i = 0;
        c61Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) hn2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            e S = LaunchActivity.S();
            wqb resourceProvider = S != null ? S.getResourceProvider() : null;
            my0 my0Var = szc.c;
            if (my0Var != null) {
                my0Var.dismiss();
                szc.c = null;
            }
            my0 h = mk9.h(1, resourceProvider, context, false);
            rzc rzcVar = new rzc(context);
            h.O = rzcVar;
            LinearLayout j = mk9.j(context, 1);
            rzcVar.addView(j, dve.e(-1, -1, op7.D1));
            TextView b = k3f.b(context, 20.0f, brb.j5, true, resourceProvider);
            mk9.q(b, 17, null, 2131742546);
            j.addView(b, dve.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                qw3 f = uw3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                op7.i(imageView);
                int L = hm.L(80.0f);
                int i3 = brb.Fi;
                ShapeDrawable K = brb.K(L, brb.p1(0.15f, brb.v0(i3, resourceProvider)));
                wrb K2 = asb.K(0.15f, i3);
                imageView.setBackground(K);
                asb.j(imageView, K, K2, null, resourceProvider);
                linearLayout.addView(imageView, dve.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            j.addView(linearLayout, dve.t(-2, -2, 49, 32, 12, 32, 12));
            c61 i4 = yqb.i(24, resourceProvider, context, true);
            i4.setText(nd6.M0(2131742545, null));
            j.addView(i4, dve.t(-1, 48, 7, 12, 12, 12, 8));
            int i5 = brb.a7;
            h.u0(i5);
            h.L(i5);
            szc.c = h;
            h.show();
            i4.setOnClickListener(new af((Object) i4, i2, (Object) h, (byte) 22));
        }
    }

    @Override // vk3
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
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
                PhotoViewer photoViewer = ((pd8) obj3).b;
                if (arrayList.size() > 1 || ((mh7) arrayList.get(0)).a == aec.h(photoViewer.U).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((mh7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            jaa.B(photoViewer.U).q0(haa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        jaa.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    bl3Var.finishFragment();
                    if (zv1Var != null) {
                        zv1Var.i6();
                        UndoView undoView = zv1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((mh7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    mh7 mh7Var = (mh7) arrayList.get(0);
                    long j3 = mh7Var.a;
                    Bundle l = ht2.l("scrollToTopOnResume", true);
                    if (fh3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (fh3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    zv1 zv1Var2 = new zv1(l);
                    if (mh7Var.b != 0) {
                        up4.a(zv1Var2, mh7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(zv1Var2, true, false)) {
                        zv1Var2.dc(arrayList2);
                        break;
                    } else {
                        bl3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                rt8 rt8Var = (rt8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                bl3 bl3Var2 = (bl3) obj;
                long j4 = ((mh7) arrayList.get(0)).a;
                ProfileActivity profileActivity = rt8Var.b;
                i3 = ((e) profileActivity).currentAccount;
                TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(-j4));
                if (N0 == null || (!N0.creator && ((tL_chatAdminRights = N0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M0 = nd6.M0(2131754456, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = hm.S2(nd6.a0("AddMembersAlertNamesText", null, 2131754392, nec.r(user), N0 == null ? "" : N0.title));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    alertDialog$Builder.j(nd6.M0(2131754456, null), new jo1((Object) rt8Var, j4, (e) bl3Var, (Object) user, (byte) 7));
                    profileActivity.showDialog(ieVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(N0, user, new qt0((Object) rt8Var, j4, (Object) bl3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                sxa sxaVar = (sxa) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                bl3 bl3Var3 = (bl3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((mh7) arrayList.get(0)).a;
                    Long l2 = (Long) gg2.e(sxaVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l2 != null ? l2.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        jk.k0(sxaVar.getContext(), sxaVar.J0, sxaVar.a, tL_starGiftUnique, longValue, new o39((Object) sxaVar, j5, (TLObject) tL_starGiftUnique, (Object) bl3Var3, (byte) 4));
                        break;
                    } else {
                        gg2.e(sxaVar.a).q(j5, new fsb(null, tL_starGiftUnique.slug), null, true);
                        bl3Var3.presentFragment(zv1.ha(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // vk3
    public final boolean s(bl3 bl3Var) {
        byte b = this.a;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fe
    public final void v(ie ieVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 23;
        Object[] objArr = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                pl9 pl9Var = (pl9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (pl9Var.a) {
                        case 0:
                            el9 el9Var = pl9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            el9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            el9 el9Var2 = pl9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            el9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                nda ndaVar = (nda) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((e) ndaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new un7(ndaVar, tL_authorization, b2));
                ((xba) obj3).d.dismiss();
                break;
            case 13:
                zla zlaVar = (zla) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((m8b) obj2).F(arrayList);
                d41.b0(zlaVar.y1).Q(R.raw.ic_delete, 36, nd6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                zlaVar.E(false);
                break;
            case 16:
                ((wcb) obj3).H0((ucb) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (brb.j0(((g0) obj2).d, (zqb) obj, true)) {
                    brb.r1(false, false);
                    brb.I1(brb.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                mwc mwcVar = (mwc) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                q38.a(cVar.a, new sb((byte) 7), null, null, null, new qp0(cVar, new xt9(mwcVar, (mwcVar.getParentLayout() == null || mwcVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (e) mwcVar.getParentLayout().getFragmentStack().get(mwcVar.getParentLayout().getFragmentStack().size() - 2), b2), (byte) 4), false, true, new h44((qi4) null, (y35) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                l11 g = ieVar.g(i, true, true);
                g.d();
                jwc jwcVar = new jwc((mwc) obj3, g, objArr == true ? 1 : 0);
                c.P("disable backup: getting phrase...");
                cVar2.E(false, true, false, new p((Object) cVar2, (Object) jwcVar, obj, (byte) 18));
                break;
            default:
                jxc jxcVar = (jxc) obj3;
                g52 g52Var = (g52) obj2;
                ai2 ai2Var = (ai2) obj;
                jxcVar.getClass();
                if (g52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = g52Var.getText().toString().trim();
                    jxcVar.h0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    jxcVar.i0 = !ai2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(jxcVar.h0);
                    TextView textView = jxcVar.Q;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(jxcVar.h0);
                        jxcVar.Q.setVisibility(0);
                    }
                    jxcVar.E0();
                    ieVar.dismiss();
                    jxcVar.s0();
                    break;
                } else {
                    int i3 = -jxcVar.p0;
                    jxcVar.p0 = i3;
                    hm.A3(i3, g52Var, null);
                    break;
                }
        }
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        cub cubVar = (cub) this.b;
        tf2 tf2Var = (tf2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        hp5 p = imageReceiver.p();
        if (!z || p == null || (bitmap = p.c) == null) {
            return;
        }
        Drawable drawable = tf2Var.b;
        if (drawable instanceof lj7) {
            lj7 lj7Var = (lj7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            lj7Var.r((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, cub.f(bitmap));
            lj7Var.s(cubVar.M);
            cubVar.invalidate();
        }
    }

    public /* synthetic */ w68(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
