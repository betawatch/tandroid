// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wj1 extends dob implements kx4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wj1(Object obj, Object obj2, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                wj1 wj1Var = new wj1((xj1) obj2, uy2Var, (byte) 0);
                wj1Var.c = obj;
                return wj1Var;
            case 1:
                wj1 wj1Var2 = new wj1((xj1) obj2, uy2Var, (byte) 1);
                wj1Var2.c = obj;
                return wj1Var2;
            case 2:
                wj1 wj1Var3 = new wj1((rca) obj2, uy2Var, (byte) 2);
                wj1Var3.c = obj;
                return wj1Var3;
            case 3:
                wj1 wj1Var4 = new wj1((List) obj2, uy2Var, (byte) 3);
                wj1Var4.c = obj;
                return wj1Var4;
            case 4:
                return new wj1((kx4) this.c, (k83) obj2, uy2Var, (byte) 4);
            case 5:
                wj1 wj1Var5 = new wj1((oa3) obj2, uy2Var, (byte) 5);
                wj1Var5.c = obj;
                return wj1Var5;
            case 6:
                return new wj1((d26) this.c, (ww4) obj2, uy2Var, (byte) 6);
            case 7:
                wj1 wj1Var6 = new wj1((fi9) obj2, uy2Var, (byte) 7);
                wj1Var6.c = obj;
                return wj1Var6;
            default:
                wj1 wj1Var7 = new wj1((fr4) obj2, uy2Var, (byte) 8);
                wj1Var7.c = obj;
                return wj1Var7;
        }
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        switch (b) {
            case 0:
                return ((wj1) create((ex8) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 1:
                return ((wj1) create((fr4) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 2:
                return ((wj1) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 3:
                return ((wj1) create((r93) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 4:
                return ((wj1) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 5:
                return ((wj1) create((o97) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 6:
                return ((wj1) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 7:
                return ((wj1) create((JSONObject) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            default:
                return ((wj1) create(obj, (uy2) obj2)).invokeSuspend(j4fVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [uy2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object im9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = j4f.a;
        Object obj3 = this.d;
        byte b2 = 1;
        qz2 qz2Var = qz2.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        gwh.b(obj);
                        return obj2;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gwh.b(obj);
                ex8 ex8Var = (ex8) this.c;
                xj1 xj1Var = (xj1) obj3;
                this.b = true;
                switch (xj1Var.d) {
                    case 0:
                        invoke = ((aa3) xj1Var.e).invoke(ex8Var, this);
                        break;
                    default:
                        invoke = ((er4) xj1Var.e).f(new gga(ex8Var), this);
                        if (invoke != qz2Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == qz2Var ? qz2Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        gwh.b(obj);
                        return obj2;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gwh.b(obj);
                fr4 fr4Var = (fr4) this.c;
                this.b = true;
                Object f = ((er4) ((xj1) obj3).e).f(fr4Var, this);
                if (f != qz2Var) {
                    f = obj2;
                }
                return f == qz2Var ? qz2Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        gwh.b(obj);
                        rca rcaVar = (rca) obj3;
                        this.b = true;
                        if (rcaVar.a(this, obj2) == qz2Var) {
                            return qz2Var;
                        }
                    } else {
                        if (!z3) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        gwh.b(obj);
                    }
                    im9Var = obj2;
                } catch (Throwable th) {
                    im9Var = new im9(th);
                }
                if (im9Var instanceof im9) {
                    obj2 = new cl1(jm9.a(im9Var));
                }
                return new el1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    gwh.b(obj);
                    r93 r93Var = (r93) this.c;
                    this.b = true;
                    return lv7.a.i((List) obj3, r93Var, this) == qz2Var ? qz2Var : obj2;
                }
                if (z4) {
                    gwh.b(obj);
                    return obj2;
                }
                vce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        gwh.b(obj);
                        return obj;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gwh.b(obj);
                kx4 kx4Var = (kx4) this.c;
                Object obj4 = ((k83) obj3).b;
                this.b = true;
                Object invoke2 = kx4Var.invoke(obj4, this);
                return invoke2 == qz2Var ? qz2Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    gwh.b(obj);
                    o97 o97Var = (o97) this.c;
                    this.b = true;
                    return ((oa3) obj3).d(o97Var, this) == qz2Var ? qz2Var : obj2;
                }
                if (z6) {
                    gwh.b(obj);
                    return obj2;
                }
                vce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                d26 d26Var = (d26) this.c;
                ThreadLocal threadLocal = d26Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        gwh.b(obj);
                        a = obj;
                        return (iq7) a;
                    }
                    gwh.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (uy5.a(obj5, bool3)) {
                        vce.b("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    ks8 ks8Var = d26Var.c;
                    w93 w93Var = new w93((ww4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = ks8Var.a(new js8(w93Var, num3, b2), this);
                    if (a == qz2Var) {
                        return qz2Var;
                    }
                    return (iq7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                fi9 fi9Var = (fi9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        gwh.b(obj);
                        return obj2;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gwh.b(obj);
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
                                    psg.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    dka dkaVar = fi9Var.e;
                                    if (num3 == 0) {
                                    }
                                    fi9Var.a.getClass();
                                    rha rhaVar = new rha(bool, d, num, new Integer(r4), new Long(tme.a().c));
                                    this.b = true;
                                    if (dkaVar.c(rhaVar, this) != qz2Var) {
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
                dka dkaVar2 = fi9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : fi9.g;
                fi9Var.a.getClass();
                rha rhaVar2 = new rha(bool, d, num, new Integer(intValue), new Long(tme.a().c));
                this.b = true;
                return dkaVar2.c(rhaVar2, this) != qz2Var ? qz2Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    gwh.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((fr4) obj3).c(obj7, this) == qz2Var ? qz2Var : obj2;
                }
                if (z9) {
                    gwh.b(obj);
                    return obj2;
                }
                vce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wj1(Object obj, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.d = obj;
    }
}
