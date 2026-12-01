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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y88 implements NativeLifecycleLock.NativeCallable, ti7, sk3, ye9, n52, ed, vw9, gcc, jhb, nq5, ksc, mi7, r01, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y88(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // sk3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // ti7
    public final void a(String str) {
        sa8 sa8Var = (sa8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        d73 d73Var = (d73) this.d;
        ya8 ya8Var = sa8Var.x;
        ya8Var.getStoriesController().q(ya8Var.r1, str, new mq7((Object) sa8Var, (Object) storyItem, (Object) d73Var, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // vw9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        xw9 xw9Var;
        ih6 ih6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        ih6 ih6Var2 = ih6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                xw9 xw9Var2 = (xw9) obj4;
                ba0 ba0Var = (ba0) obj3;
                r44 r44Var = ba0Var.c;
                String str = ba0Var.a;
                db0 db0Var = (db0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = xw9Var2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * xw9Var2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                ca0 ca0Var = xw9Var2.d;
                if (simpleQueryForLong >= ca0Var.a) {
                    xw9Var2.e(1L, ih6Var2, str);
                    return -1L;
                }
                Long b2 = xw9.b(sQLiteDatabase, db0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", db0Var.a);
                    contentValues.put("priority", Integer.valueOf(ir8.a(db0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = db0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = ca0Var.e;
                byte[] bArr2 = r44Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(ba0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(ba0Var.e));
                contentValues2.put("payload_encoding", r44Var.a.a);
                contentValues2.put("code", ba0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", ba0Var.g);
                contentValues2.put("pseudonymous_id", ba0Var.h);
                contentValues2.put("experiment_ids_clear_blob", ba0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", ba0Var.j);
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
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(ba0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                xw9 xw9Var3 = (xw9) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                db0 db0Var2 = (db0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    aa0 aa0Var = new aa0();
                    aa0Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        u5d.j("Null transportName");
                        return null;
                    }
                    aa0Var.a = string;
                    aa0Var.f = Long.valueOf(cursor2.getLong(i5));
                    aa0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        aa0Var.e = new r44(string2 == null ? xw9.f : new v44(string2), cursor2.getBlob(5));
                        xw9Var = xw9Var3;
                    } else {
                        String string3 = cursor2.getString(4);
                        v44 v44Var = string3 == null ? xw9.f : new v44(string3);
                        Cursor query = xw9Var3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                xw9 xw9Var4 = xw9Var3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    xw9Var3 = xw9Var4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            xw9Var = xw9Var3;
                            query.close();
                            aa0Var.e = new r44(v44Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        aa0Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        aa0Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        aa0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        aa0Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        aa0Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new qa0(j, db0Var2, aa0Var.b()));
                    xw9Var3 = xw9Var;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                xw9 xw9Var5 = (xw9) obj4;
                HashMap hashMap = (HashMap) obj3;
                e4d e4dVar = (e4d) obj2;
                ArrayList arrayList3 = (ArrayList) e4dVar.c;
                Cursor cursor3 = (Cursor) obj;
                xw9Var5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    ih6 ih6Var3 = ih6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            ih6Var3 = ih6.c;
                        } else if (i14 == 2) {
                            ih6Var = ih6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new jh6(j2, ih6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            ih6Var3 = ih6.e;
                        } else if (i14 == i3) {
                            ih6Var3 = ih6.f;
                        } else if (i14 == i2) {
                            ih6Var3 = ih6.h;
                        } else if (i14 == i) {
                            ih6Var3 = ih6.n;
                        } else {
                            nye.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    ih6Var = ih6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new jh6(j22, ih6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = lh6.c;
                    arrayList3.add(new lh6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long e = xw9Var5.b.e();
                SQLiteDatabase a = xw9Var5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        zwb zwbVar = new zwb(rawQuery.getLong(0), e);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        e4dVar.b = zwbVar;
                        e4dVar.d = new q25(new eab(xw9Var5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * xw9Var5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), ca0.f.a));
                        e4dVar.e = (String) xw9Var5.e.get();
                        return new kk2((zwb) e4dVar.b, DesugarCollections.unmodifiableList(arrayList3), (q25) e4dVar.d, (String) e4dVar.e);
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

    @Override // n52
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        rl9 rl9Var = (rl9) this.b;
        xk0 xk0Var = (xk0) this.c;
        j22 j22Var = (j22) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        vl9 vl9Var = rl9Var.Q.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) xk0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        vl9 vl9Var2 = rl9Var.Q.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        j22Var.W(true);
        rl9Var.Q.post(new yk9(rl9Var, xk0Var, (byte) 0));
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        ewb ewbVar = (ewb) this.b;
        qf2 qf2Var = (qf2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        lq5 p = imageReceiver.p();
        if (!z || p == null || (bitmap = p.c) == null) {
            return;
        }
        Drawable drawable = qf2Var.b;
        if (drawable instanceof tk7) {
            tk7 tk7Var = (tk7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            tk7Var.r((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, ewb.f(bitmap));
            tk7Var.s(ewbVar.M);
            ewbVar.invalidate();
        }
    }

    @Override // ksc
    public final void c(lsc lscVar) {
        vpc vpcVar = (vpc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        msc mscVar = (msc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            gl.r(vpcVar.S0);
            vpcVar.R0 = false;
            if (vpcVar.w0.isTouchExplorationEnabled()) {
                lscVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? ue6.M0(2131754726, null) : ue6.M0(2131754725, null));
            }
            mscVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // ye9
    public final void call() {
        t31 t31Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    t31Var = null;
                } else {
                    try {
                        t31Var = new t31(obj2);
                    } catch (g41 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(t31Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new t31(new FailureResponse((Exception) obj2)));
                    break;
                } catch (g41 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // jhb
    public final void d(Canvas canvas, RectF rectF, float f) {
        joa joaVar = (joa) this.b;
        bb9 bb9Var = (bb9) this.c;
        int[] iArr = (int[]) this.d;
        joaVar.c(canvas, rectF, f);
        joaVar.f(canvas, rectF, f);
        if (joaVar.h) {
            joaVar.b(canvas, rectF, f);
        } else {
            joaVar.e(canvas, rectF, f);
        }
        if (bb9Var != null && bb9Var.b0 && bb9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            bb9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // gcc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((x6a) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // mi7
    public final void i(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        gqc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override // r01
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((yd2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        dn2 dn2Var = (dn2) this.b;
        o51 o51Var = (o51) this.c;
        int[] iArr = (int[]) this.d;
        zd4.b("wear-auth: /answer delivered to " + ((String) dn2Var.e));
        int i = 0;
        o51Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) dn2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            atb resourceProvider = S != null ? S.getResourceProvider() : null;
            yx0 yx0Var = c2d.c;
            if (yx0Var != null) {
                yx0Var.dismiss();
                c2d.c = null;
            }
            yx0 h = nm9.h(1, resourceProvider, context, false);
            b2d b2dVar = new b2d(context);
            h.N = b2dVar;
            LinearLayout i3 = nm9.i(context, 1);
            b2dVar.addView(i3, vxe.e(-1, -1, or7.D1));
            TextView b = v5f.b(context, 20.0f, etb.j5, true, resourceProvider);
            nm9.p(b, 17, null, 2131742495);
            i3.addView(b, vxe.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                uw3 f = yw3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                or7.i(imageView);
                int M = gl.M(80.0f);
                int i4 = etb.Fi;
                ShapeDrawable K = etb.K(M, etb.p1(0.15f, etb.v0(i4, resourceProvider)));
                ytb K2 = cub.K(0.15f, i4);
                imageView.setBackground(K);
                cub.j(imageView, K, K2, null, resourceProvider);
                linearLayout.addView(imageView, vxe.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            i3.addView(linearLayout, vxe.t(-2, -2, 49, 32, 12, 32, 12));
            o51 i5 = psb.i(24, resourceProvider, context, true);
            i5.setText(ue6.M0(2131742494, null));
            i3.addView(i5, vxe.t(-1, 48, 7, 12, 12, 12, 8));
            int i6 = etb.a7;
            h.p0(i6);
            h.I(i6);
            c2d.c = h;
            h.show();
            i5.setOnClickListener(new zd((Object) i5, i2, (Object) h, (byte) 23));
        }
    }

    @Override // sk3
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, y4c y4cVar) {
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
                ov1 ov1Var = (ov1) obj;
                PhotoViewer photoViewer = ((sf8) obj3).b;
                if (arrayList.size() > 1 || ((ui7) arrayList.get(0)).a == dgc.h(photoViewer.U).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((ui7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            oca.B(photoViewer.U).q0(mca.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        oca.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    yk3Var.finishFragment();
                    if (ov1Var != null) {
                        ov1Var.i6();
                        UndoView undoView = ov1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((ui7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    ui7 ui7Var = (ui7) arrayList.get(0);
                    long j3 = ui7Var.a;
                    Bundle l = et2.l("scrollToTopOnResume", true);
                    if (bh3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (bh3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    ov1 ov1Var2 = new ov1(l);
                    if (ui7Var.b != 0) {
                        qq4.a(ov1Var2, ui7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(ov1Var2, true, false)) {
                        ov1Var2.bc(arrayList2);
                        break;
                    } else {
                        yk3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                vv8 vv8Var = (vv8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                yk3 yk3Var2 = (yk3) obj;
                long j4 = ((ui7) arrayList.get(0)).a;
                ProfileActivity profileActivity = vv8Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                TLRPC.Chat M0 = fg7.s1(i3).M0(Long.valueOf(-j4));
                if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = ue6.M0(2131754456, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M02;
                    hdVar.U = gl.T2(ue6.a0("AddMembersAlertNamesText", null, 2131754392, rgc.r(user), M0 == null ? "" : M0.title));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    alertDialog$Builder.j(ue6.M0(2131754456, null), new xn1((Object) vv8Var, j4, (org.telegram.ui.ActionBar.e) yk3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(hdVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(M0, user, new bt0((Object) vv8Var, j4, (Object) yk3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                xza xzaVar = (xza) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                yk3 yk3Var3 = (yk3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((ui7) arrayList.get(0)).a;
                    Long l2 = (Long) dg2.e(xzaVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l2 != null ? l2.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        ij.k0(xzaVar.getContext(), xzaVar.H0, xzaVar.a, tL_starGiftUnique, longValue, new r59((Object) xzaVar, j5, (TLObject) tL_starGiftUnique, (Object) yk3Var3, (byte) 4));
                        break;
                    } else {
                        dg2.e(xzaVar.a).q(j5, new hub(null, tL_starGiftUnique.slug), null, true);
                        yk3Var3.presentFragment(ov1.ga(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ed
    public final void r(hd hdVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 23;
        Object[] objArr = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                qn9 qn9Var = (qn9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (qn9Var.a) {
                        case 0:
                            fn9 fn9Var = qn9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            fn9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            fn9 fn9Var2 = qn9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            fn9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                sfa sfaVar = (sfa) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) sfaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new bp7(sfaVar, tL_authorization, b2));
                ((cea) obj3).d.dismiss();
                break;
            case 13:
                foa foaVar = (foa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((rab) obj2).F(arrayList);
                p31.b0(foaVar.y1).Q(R.raw.ic_delete, 36, ue6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                foaVar.E(false);
                break;
            case 16:
                ((zeb) obj3).B0((xeb) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (etb.j0(((g0) obj2).d, (ctb) obj, true)) {
                    etb.r1(false, false);
                    etb.I1(etb.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                syc sycVar = (syc) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                s58.a(cVar.a, new rb((byte) 7), null, null, null, new bp0(cVar, new zv9(sycVar, (sycVar.getParentLayout() == null || sycVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) sycVar.getParentLayout().getFragmentStack().get(sycVar.getParentLayout().getFragmentStack().size() - 2), b2), (byte) 4), false, true, new k44((lj4) null, (v45) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                x01 g = hdVar.g(i, true, true);
                g.d();
                pyc pycVar = new pyc((syc) obj3, g, objArr == true ? 1 : 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p((Object) cVar2, (Object) pycVar, obj, (byte) 18));
                break;
            default:
                pzc pzcVar = (pzc) obj3;
                a52 a52Var = (a52) obj2;
                vh2 vh2Var = (vh2) obj;
                pzcVar.getClass();
                if (a52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = a52Var.getText().toString().trim();
                    pzcVar.h0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    pzcVar.i0 = !vh2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(pzcVar.h0);
                    TextView textView = pzcVar.Q;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(pzcVar.h0);
                        pzcVar.Q.setVisibility(0);
                    }
                    pzcVar.E0();
                    hdVar.dismiss();
                    pzcVar.s0();
                    break;
                } else {
                    int i3 = -pzcVar.p0;
                    pzcVar.p0 = i3;
                    gl.B3(i3, a52Var, null);
                    break;
                }
        }
    }

    @Override // sk3
    public final boolean s(yk3 yk3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ y88(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
