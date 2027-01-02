// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zi1 extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zi1(Object obj, Object obj2, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                zi1 zi1Var = new zi1((aj1) obj2, iw2Var, (byte) 0);
                zi1Var.c = obj;
                return zi1Var;
            case 1:
                zi1 zi1Var2 = new zi1((aj1) obj2, iw2Var, (byte) 1);
                zi1Var2.c = obj;
                return zi1Var2;
            case 2:
                zi1 zi1Var3 = new zi1((x3a) obj2, iw2Var, (byte) 2);
                zi1Var3.c = obj;
                return zi1Var3;
            case 3:
                zi1 zi1Var4 = new zi1((List) obj2, iw2Var, (byte) 3);
                zi1Var4.c = obj;
                return zi1Var4;
            case 4:
                return new zi1((bt4) this.c, (s53) obj2, iw2Var, (byte) 4);
            case 5:
                zi1 zi1Var5 = new zi1((w73) obj2, iw2Var, (byte) 5);
                zi1Var5.c = obj;
                return zi1Var5;
            case 6:
                return new zi1((qw5) this.c, (ns4) obj2, iw2Var, (byte) 6);
            case 7:
                zi1 zi1Var6 = new zi1((ua9) obj2, iw2Var, (byte) 7);
                zi1Var6.c = obj;
                return zi1Var6;
            default:
                zi1 zi1Var7 = new zi1((an4) obj2, iw2Var, (byte) 8);
                zi1Var7.c = obj;
                return zi1Var7;
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        switch (b) {
            case 0:
                return ((zi1) create((sq8) obj, (iw2) obj2)).invokeSuspend(egfVar);
            case 1:
                return ((zi1) create((an4) obj, (iw2) obj2)).invokeSuspend(egfVar);
            case 2:
                return ((zi1) create((cx2) obj, (iw2) obj2)).invokeSuspend(egfVar);
            case 3:
                return ((zi1) create((z63) obj, (iw2) obj2)).invokeSuspend(egfVar);
            case 4:
                return ((zi1) create((cx2) obj, (iw2) obj2)).invokeSuspend(egfVar);
            case 5:
                return ((zi1) create((k47) obj, (iw2) obj2)).invokeSuspend(egfVar);
            case 6:
                return ((zi1) create((cx2) obj, (iw2) obj2)).invokeSuspend(egfVar);
            case 7:
                return ((zi1) create((JSONObject) obj, (iw2) obj2)).invokeSuspend(egfVar);
            default:
                return ((zi1) create(obj, (iw2) obj2)).invokeSuspend(egfVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x0253, code lost:
    
        if (r0 == r6) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0260, code lost:
    
        r0 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x025e, code lost:
    
        if (r0 != r6) goto L147;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d5  */
    /* JADX WARN: Type inference failed for: r7v0, types: [iw2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object te9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = egf.a;
        Object obj3 = this.d;
        byte b2 = 1;
        dx2 dx2Var = dx2.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        d8i.b(obj);
                        return obj2;
                    }
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d8i.b(obj);
                sq8 sq8Var = (sq8) this.c;
                aj1 aj1Var = (aj1) obj3;
                this.b = true;
                switch (aj1Var.d) {
                    case 0:
                        invoke = ((i73) aj1Var.e).invoke(sq8Var, this);
                        break;
                    default:
                        invoke = ((zm4) aj1Var.e).q(new g7a(sq8Var), this);
                        if (invoke != dx2Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == dx2Var ? dx2Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        d8i.b(obj);
                        return obj2;
                    }
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d8i.b(obj);
                an4 an4Var = (an4) this.c;
                this.b = true;
                Object q = ((zm4) ((aj1) obj3).e).q(an4Var, this);
                if (q != dx2Var) {
                    q = obj2;
                }
                return q == dx2Var ? dx2Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        d8i.b(obj);
                        x3a x3aVar = (x3a) obj3;
                        this.b = true;
                        if (x3aVar.a(this, obj2) == dx2Var) {
                            return dx2Var;
                        }
                    } else {
                        if (!z3) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d8i.b(obj);
                    }
                    te9Var = obj2;
                } catch (Throwable th) {
                    te9Var = new te9(th);
                }
                if (te9Var instanceof te9) {
                    obj2 = new dk1(ue9.a(te9Var));
                }
                return new fk1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    d8i.b(obj);
                    z63 z63Var = (z63) this.c;
                    this.b = true;
                    return yl6.c.i((List) obj3, z63Var, this) == dx2Var ? dx2Var : obj2;
                }
                if (z4) {
                    d8i.b(obj);
                    return obj2;
                }
                fce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        d8i.b(obj);
                        return obj;
                    }
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d8i.b(obj);
                bt4 bt4Var = (bt4) this.c;
                Object obj4 = ((s53) obj3).b;
                this.b = true;
                Object invoke2 = bt4Var.invoke(obj4, this);
                return invoke2 == dx2Var ? dx2Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    d8i.b(obj);
                    k47 k47Var = (k47) this.c;
                    this.b = true;
                    return ((w73) obj3).d(k47Var, this) == dx2Var ? dx2Var : obj2;
                }
                if (z6) {
                    d8i.b(obj);
                    return obj2;
                }
                fce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                qw5 qw5Var = (qw5) this.c;
                ThreadLocal threadLocal = qw5Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d8i.b(obj);
                        a = obj;
                        return (tk7) a;
                    }
                    d8i.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (mt5.a(obj5, bool3)) {
                        fce.b("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    fm8 fm8Var = qw5Var.c;
                    e73 e73Var = new e73((ns4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = fm8Var.a(new em8(e73Var, num3, b2), this);
                    if (a == dx2Var) {
                        return dx2Var;
                    }
                    return (tk7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                ua9 ua9Var = (ua9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        d8i.b(obj);
                        return obj2;
                    }
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d8i.b(obj);
                JSONObject jSONObject = (JSONObject) this.c;
                Log.d("FirebaseSessions", "Fetched settings: " + jSONObject);
                if (jSONObject.has("app_quality")) {
                    Object obj6 = jSONObject.get("app_quality");
                    obj6.getClass();
                    JSONObject jSONObject2 = (JSONObject) obj6;
                    try {
                        bool2 = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                        try {
                            d2 = jSONObject2.has("sampling_rate") ? (Double) jSONObject2.get("sampling_rate") : null;
                            try {
                                num2 = jSONObject2.has("session_timeout_seconds") ? (Integer) jSONObject2.get("session_timeout_seconds") : null;
                                try {
                                    if (jSONObject2.has("cache_duration")) {
                                        num4 = (Integer) jSONObject2.get("cache_duration");
                                    }
                                } catch (JSONException e) {
                                    e = e;
                                    c4h.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    bba bbaVar = ua9Var.e;
                                    if (num3 == 0) {
                                    }
                                    ua9Var.a.getClass();
                                    q8a q8aVar = new q8a(bool, d, num, new Integer(r4), new Long(uye.a().c));
                                    this.b = true;
                                    if (bbaVar.c(q8aVar, this) != dx2Var) {
                                    }
                                }
                            } catch (JSONException e2) {
                                e = e2;
                                num2 = null;
                            }
                        } catch (JSONException e3) {
                            e = e3;
                            num2 = null;
                            d2 = null;
                        }
                    } catch (JSONException e4) {
                        e = e4;
                        num2 = null;
                        d2 = null;
                        bool2 = null;
                    }
                    num = num2;
                    d = d2;
                    bool = bool2;
                    num3 = num4;
                } else {
                    bool = null;
                    d = null;
                    num = null;
                }
                bba bbaVar2 = ua9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : ua9.g;
                ua9Var.a.getClass();
                q8a q8aVar2 = new q8a(bool, d, num, new Integer(intValue), new Long(uye.a().c));
                this.b = true;
                return bbaVar2.c(q8aVar2, this) != dx2Var ? dx2Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    d8i.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((an4) obj3).c(obj7, this) == dx2Var ? dx2Var : obj2;
                }
                if (z9) {
                    d8i.b(obj);
                    return obj2;
                }
                fce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zi1(Object obj, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.d = obj;
    }
}
