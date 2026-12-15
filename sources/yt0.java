// default package

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.AudioTrack;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt0 implements jhc, mg3, vd, NativeLifecycleLock.NativePointerCallable, sf9, yi7, y0a, tqb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yt0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // yi7
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        bm.f3(new du0((f09) this.c, this.b, tL_chatAdminRights, str, z, (om3) this.d));
    }

    @Override // y0a
    public final Object apply(Object obj) {
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((vk6) this.d).a;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            boolean z = rawQuery.getCount() > 0;
            rawQuery.close();
            long j = this.b;
            if (z) {
                sQLiteDatabase.execSQL(ct8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(b));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$addTrack$0;
        lambda$addTrack$0 = ((MediaStream) this.c).lambda$addTrack$0(this.b, (AudioTrack) this.d, j);
        return lambda$addTrack$0;
    }

    @Override // mg3
    public final void d(a69 a69Var) {
        ((q13) a69Var.get()).d((String) this.c, this.b, (xb0) this.d);
    }

    @Override // sf9
    public final void g(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.s7;
        profileActivity.J2(context, this.b, view, i, f, f2);
    }

    @Override // jhc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((ju0) this.c).q0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // tqb
    public final Object m() {
        kb0 kb0Var = (kb0) this.c;
        cc0 cc0Var = (cc0) this.d;
        a1a a1aVar = (a1a) kb0Var.c;
        long c = ((zl2) kb0Var.g).c() + this.b;
        a1aVar.getClass();
        a1aVar.c(new m12(c, cc0Var));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                r43 r43Var = (r43) obj2;
                o61 o61Var = (o61) obj;
                if (!o61Var.R) {
                    o61Var.setLoading(true);
                    TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                    getgroupcallstreamrtmpurl.peer = lj7.s1(r43Var.a).j1(j);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(r43Var.a).sendRequest(getgroupcallstreamrtmpurl, new p43(r43Var, o61Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                fp1 fp1Var = new fp1((Object) eVar, this.b, (e) twoStepVerificationActivity, obj, (byte) 3);
                twoStepVerificationActivity.Z = (byte) 1;
                twoStepVerificationActivity.b0 = fp1Var;
                twoStepVerificationActivity.y0(new k75(eVar, twoStepVerificationActivity, objArr2 == true ? 1 : 0));
                break;
            case 4:
                uf5 uf5Var = (uf5) obj2;
                lj7.s1(uf5Var.j1.a).k(uf5Var.U0(), (TLRPC.User) obj, null, (e) uf5Var.X1.N().getFragmentStack().get(uf5Var.X1.N().getFragmentStack().size() - 1), false, new hu((Object) uf5Var, j, (byte) 16), null);
                break;
            case 9:
                s4b s4bVar = (s4b) obj2;
                u11 h = deVar.h(-1, true, true);
                h.d();
                TL_stars.deleteStarGift deletestargift = new TL_stars.deleteStarGift();
                deletestargift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(s4bVar.a).sendRequest(deletestargift, new df7((Object) s4bVar, (Object) h, this.b, (byte) 16));
                break;
            default:
                sjb sjbVar = (sjb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                sjbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    sjbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                sjbVar.j(true);
                sjbVar.f(true);
                sjbVar.g(true);
                deVar.dismiss();
                sjbVar.y.M = true;
                break;
        }
    }

    @Override // sf9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ yt0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override // sf9
    public final void l(View view, float f, float f2) {
    }
}
