// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xj1 extends lqb implements lx4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xj1(Object obj, Object obj2, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                xj1 xj1Var = new xj1((yj1) obj2, wy2Var, (byte) 0);
                xj1Var.c = obj;
                return xj1Var;
            case 1:
                xj1 xj1Var2 = new xj1((yj1) obj2, wy2Var, (byte) 1);
                xj1Var2.c = obj;
                return xj1Var2;
            case 2:
                xj1 xj1Var3 = new xj1((lea) obj2, wy2Var, (byte) 2);
                xj1Var3.c = obj;
                return xj1Var3;
            case 3:
                xj1 xj1Var4 = new xj1((List) obj2, wy2Var, (byte) 3);
                xj1Var4.c = obj;
                return xj1Var4;
            case 4:
                return new xj1((lx4) this.c, (l83) obj2, wy2Var, (byte) 4);
            case 5:
                xj1 xj1Var5 = new xj1((pa3) obj2, wy2Var, (byte) 5);
                xj1Var5.c = obj;
                return xj1Var5;
            case 6:
                return new xj1((e26) this.c, (xw4) obj2, wy2Var, (byte) 6);
            case 7:
                xj1 xj1Var6 = new xj1((xj9) obj2, wy2Var, (byte) 7);
                xj1Var6.c = obj;
                return xj1Var6;
            default:
                xj1 xj1Var7 = new xj1((gr4) obj2, wy2Var, (byte) 8);
                xj1Var7.c = obj;
                return xj1Var7;
        }
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        switch (b) {
            case 0:
                return ((xj1) create((vy8) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 1:
                return ((xj1) create((gr4) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 2:
                return ((xj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 3:
                return ((xj1) create((s93) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 4:
                return ((xj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 5:
                return ((xj1) create((ua7) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 6:
                return ((xj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 7:
                return ((xj1) create((JSONObject) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            default:
                return ((xj1) create(obj, (wy2) obj2)).invokeSuspend(a8fVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [wy2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object bo9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = a8f.a;
        Object obj3 = this.d;
        byte b2 = 1;
        sz2 sz2Var = sz2.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        wzh.b(obj);
                        return obj2;
                    }
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wzh.b(obj);
                vy8 vy8Var = (vy8) this.c;
                yj1 yj1Var = (yj1) obj3;
                this.b = true;
                switch (yj1Var.d) {
                    case 0:
                        invoke = ((ba3) yj1Var.e).invoke(vy8Var, this);
                        break;
                    default:
                        invoke = ((fr4) yj1Var.e).f(new aia(vy8Var), this);
                        if (invoke != sz2Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == sz2Var ? sz2Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        wzh.b(obj);
                        return obj2;
                    }
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wzh.b(obj);
                gr4 gr4Var = (gr4) this.c;
                this.b = true;
                Object f = ((fr4) ((yj1) obj3).e).f(gr4Var, this);
                if (f != sz2Var) {
                    f = obj2;
                }
                return f == sz2Var ? sz2Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        wzh.b(obj);
                        lea leaVar = (lea) obj3;
                        this.b = true;
                        if (leaVar.a(this, obj2) == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (!z3) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wzh.b(obj);
                    }
                    bo9Var = obj2;
                } catch (Throwable th) {
                    bo9Var = new bo9(th);
                }
                if (bo9Var instanceof bo9) {
                    obj2 = new dl1(co9.a(bo9Var));
                }
                return new fl1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    wzh.b(obj);
                    s93 s93Var = (s93) this.c;
                    this.b = true;
                    return vs6.c.i((List) obj3, s93Var, this) == sz2Var ? sz2Var : obj2;
                }
                if (z4) {
                    wzh.b(obj);
                    return obj2;
                }
                rfe.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        wzh.b(obj);
                        return obj;
                    }
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wzh.b(obj);
                lx4 lx4Var = (lx4) this.c;
                Object obj4 = ((l83) obj3).b;
                this.b = true;
                Object invoke2 = lx4Var.invoke(obj4, this);
                return invoke2 == sz2Var ? sz2Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    wzh.b(obj);
                    ua7 ua7Var = (ua7) this.c;
                    this.b = true;
                    return ((pa3) obj3).d(ua7Var, this) == sz2Var ? sz2Var : obj2;
                }
                if (z6) {
                    wzh.b(obj);
                    return obj2;
                }
                rfe.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                e26 e26Var = (e26) this.c;
                ThreadLocal threadLocal = e26Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wzh.b(obj);
                        a = obj;
                        return (nr7) a;
                    }
                    wzh.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (vy5.a(obj5, bool3)) {
                        rfe.b("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    cu8 cu8Var = e26Var.c;
                    x93 x93Var = new x93((xw4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = cu8Var.a(new bu8(x93Var, num3, b2), this);
                    if (a == sz2Var) {
                        return sz2Var;
                    }
                    return (nr7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                xj9 xj9Var = (xj9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        wzh.b(obj);
                        return obj2;
                    }
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wzh.b(obj);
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
                                    jwg.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    yla ylaVar = xj9Var.e;
                                    if (num3 == 0) {
                                    }
                                    xj9Var.a.getClass();
                                    lja ljaVar = new lja(bool, d, num, new Integer(r4), new Long(upe.a().c));
                                    this.b = true;
                                    if (ylaVar.c(ljaVar, this) != sz2Var) {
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
                yla ylaVar2 = xj9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : xj9.g;
                xj9Var.a.getClass();
                lja ljaVar2 = new lja(bool, d, num, new Integer(intValue), new Long(upe.a().c));
                this.b = true;
                return ylaVar2.c(ljaVar2, this) != sz2Var ? sz2Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    wzh.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((gr4) obj3).c(obj7, this) == sz2Var ? sz2Var : obj2;
                }
                if (z9) {
                    wzh.b(obj);
                    return obj2;
                }
                rfe.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xj1(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = obj;
    }
}
