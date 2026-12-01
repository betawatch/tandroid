// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wi1 extends alb implements hu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wi1(Object obj, Object obj2, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                wi1 wi1Var = new wi1((xi1) obj2, dy2Var, (byte) 0);
                wi1Var.c = obj;
                return wi1Var;
            case 1:
                wi1 wi1Var2 = new wi1((xi1) obj2, dy2Var, (byte) 1);
                wi1Var2.c = obj;
                return wi1Var2;
            case 2:
                wi1 wi1Var3 = new wi1((j9a) obj2, dy2Var, (byte) 2);
                wi1Var3.c = obj;
                return wi1Var3;
            case 3:
                wi1 wi1Var4 = new wi1((List) obj2, dy2Var, (byte) 3);
                wi1Var4.c = obj;
                return wi1Var4;
            case 4:
                return new wi1((hu4) this.c, (q73) obj2, dy2Var, (byte) 4);
            case 5:
                wi1 wi1Var5 = new wi1((u93) obj2, dy2Var, (byte) 5);
                wi1Var5.c = obj;
                return wi1Var5;
            case 6:
                return new wi1((dy5) this.c, (tt4) obj2, dy2Var, (byte) 6);
            case 7:
                wi1 wi1Var6 = new wi1((te9) obj2, dy2Var, (byte) 7);
                wi1Var6.c = obj;
                return wi1Var6;
            default:
                wi1 wi1Var7 = new wi1((no4) obj2, dy2Var, (byte) 8);
                wi1Var7.c = obj;
                return wi1Var7;
        }
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        switch (b) {
            case 0:
                return ((wi1) create((kt8) obj, (dy2) obj2)).invokeSuspend(jecVar);
            case 1:
                return ((wi1) create((no4) obj, (dy2) obj2)).invokeSuspend(jecVar);
            case 2:
                return ((wi1) create((yy2) obj, (dy2) obj2)).invokeSuspend(jecVar);
            case 3:
                return ((wi1) create((x83) obj, (dy2) obj2)).invokeSuspend(jecVar);
            case 4:
                return ((wi1) create((yy2) obj, (dy2) obj2)).invokeSuspend(jecVar);
            case 5:
                return ((wi1) create((p67) obj, (dy2) obj2)).invokeSuspend(jecVar);
            case 6:
                return ((wi1) create((yy2) obj, (dy2) obj2)).invokeSuspend(jecVar);
            case 7:
                return ((wi1) create((JSONObject) obj, (dy2) obj2)).invokeSuspend(jecVar);
            default:
                return ((wi1) create(obj, (dy2) obj2)).invokeSuspend(jecVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [dy2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object bj9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = jec.a;
        Object obj3 = this.d;
        byte b2 = 1;
        zy2 zy2Var = zy2.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        l3f.b(obj);
                        return obj2;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l3f.b(obj);
                kt8 kt8Var = (kt8) this.c;
                xi1 xi1Var = (xi1) obj3;
                this.b = true;
                switch (xi1Var.d) {
                    case 0:
                        invoke = ((g93) xi1Var.e).invoke(kt8Var, this);
                        break;
                    default:
                        invoke = ((mo4) xi1Var.e).k(new ada(kt8Var), this);
                        if (invoke != zy2Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == zy2Var ? zy2Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        l3f.b(obj);
                        return obj2;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l3f.b(obj);
                no4 no4Var = (no4) this.c;
                this.b = true;
                Object k = ((mo4) ((xi1) obj3).e).k(no4Var, this);
                if (k != zy2Var) {
                    k = obj2;
                }
                return k == zy2Var ? zy2Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        l3f.b(obj);
                        j9a j9aVar = (j9a) obj3;
                        this.b = true;
                        if (j9aVar.a(this, obj2) == zy2Var) {
                            return zy2Var;
                        }
                    } else {
                        if (!z3) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l3f.b(obj);
                    }
                    bj9Var = obj2;
                } catch (Throwable th) {
                    bj9Var = new bj9(th);
                }
                if (bj9Var instanceof bj9) {
                    obj2 = new bk1(cj9.a(bj9Var));
                }
                return new dk1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    l3f.b(obj);
                    x83 x83Var = (x83) this.c;
                    this.b = true;
                    return ao6.c.Q((List) obj3, x83Var, this) == zy2Var ? zy2Var : obj2;
                }
                if (z4) {
                    l3f.b(obj);
                    return obj2;
                }
                qmb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        l3f.b(obj);
                        return obj;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l3f.b(obj);
                hu4 hu4Var = (hu4) this.c;
                Object obj4 = ((q73) obj3).b;
                this.b = true;
                Object invoke2 = hu4Var.invoke(obj4, this);
                return invoke2 == zy2Var ? zy2Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    l3f.b(obj);
                    p67 p67Var = (p67) this.c;
                    this.b = true;
                    return ((u93) obj3).d(p67Var, this) == zy2Var ? zy2Var : obj2;
                }
                if (z6) {
                    l3f.b(obj);
                    return obj2;
                }
                qmb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                dy5 dy5Var = (dy5) this.c;
                ThreadLocal threadLocal = dy5Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l3f.b(obj);
                        a = obj;
                        return (dn7) a;
                    }
                    l3f.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (vu5.a(obj5, bool3)) {
                        qmb.g("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    no8 no8Var = dy5Var.c;
                    c93 c93Var = new c93((tt4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = no8Var.a(new mo8(c93Var, num3, b2), this);
                    if (a == zy2Var) {
                        return zy2Var;
                    }
                    return (dn7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                te9 te9Var = (te9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        l3f.b(obj);
                        return obj2;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l3f.b(obj);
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
                                    qzd.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    uga ugaVar = te9Var.e;
                                    if (num3 == 0) {
                                    }
                                    te9Var.a.getClass();
                                    iea ieaVar = new iea(bool, d, num, new Integer(r4), new Long(uwb.a().c));
                                    this.b = true;
                                    if (ugaVar.c(ieaVar, this) != zy2Var) {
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
                uga ugaVar2 = te9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : te9.g;
                te9Var.a.getClass();
                iea ieaVar2 = new iea(bool, d, num, new Integer(intValue), new Long(uwb.a().c));
                this.b = true;
                return ugaVar2.c(ieaVar2, this) != zy2Var ? zy2Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    l3f.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((no4) obj3).c(obj7, this) == zy2Var ? zy2Var : obj2;
                }
                if (z9) {
                    l3f.b(obj);
                    return obj2;
                }
                qmb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wi1(Object obj, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.d = obj;
    }
}
