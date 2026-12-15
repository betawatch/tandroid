// default package

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yod extends wsd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ ri9 s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yod(ri9 ri9Var, int[] iArr) {
        super(ri9Var, true);
        this.r = (byte) 0;
        this.s = ri9Var;
        this.t = iArr;
    }

    @Override // wsd
    public final void n() {
        JSONObject jSONObject;
        byte b = this.r;
        Object obj = this.t;
        ri9 ri9Var = this.s;
        boolean z = false;
        switch (b) {
            case 0:
                iod iodVar = ri9Var.c;
                pod o = o();
                int[] iArr = (int[]) obj;
                iodVar.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l = iodVar.l();
                try {
                    jSONObject2.put("requestId", l);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEMS");
                    jSONObject2.put("mediaSessionId", iodVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject2.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                iodVar.n(l, jSONObject2.toString());
                iodVar.s.a(l, o);
                break;
            case 1:
                iod iodVar2 = ri9Var.c;
                pod o2 = o();
                mz6 mz6Var = (mz6) obj;
                iodVar2.getClass();
                MediaInfo mediaInfo = mz6Var.a;
                f07 f07Var = mz6Var.b;
                if (mediaInfo != null || f07Var != null) {
                    long[] jArr = mz6Var.f;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        MediaInfo mediaInfo2 = mz6Var.a;
                        if (mediaInfo2 != null) {
                            jSONObject3.put("media", mediaInfo2.b());
                        }
                        if (f07Var != null) {
                            jSONObject3.put("queueData", f07Var.b());
                        }
                        jSONObject3.putOpt("autoplay", mz6Var.c);
                        long j = mz6Var.d;
                        if (j != -1) {
                            Pattern pattern = ef1.a;
                            jSONObject3.put("currentTime", j / 1000.0d);
                        }
                        jSONObject3.put("playbackRate", mz6Var.e);
                        jSONObject3.putOpt("credentials", mz6Var.r);
                        jSONObject3.putOpt("credentialsType", mz6Var.s);
                        jSONObject3.putOpt("atvCredentials", mz6Var.w);
                        jSONObject3.putOpt("atvCredentialsType", mz6Var.x);
                        if (jArr != null) {
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i2 = 0; i2 < jArr.length; i2++) {
                                jSONArray2.put(i2, jArr[i2]);
                            }
                            jSONObject3.put("activeTrackIds", jSONArray2);
                        }
                        jSONObject3.putOpt("customData", mz6Var.n);
                        jSONObject3.put("requestId", mz6Var.y);
                        jSONObject = jSONObject3;
                    } catch (JSONException e) {
                        zk6 zk6Var = mz6.E;
                        Log.e(zk6Var.a, zk6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                        jSONObject = new JSONObject();
                    }
                    long l2 = iodVar2.l();
                    try {
                        jSONObject.put("requestId", l2);
                        jSONObject.put(TeXSymbolParser.TYPE_ATTR, "LOAD");
                    } catch (JSONException unused2) {
                    }
                    iodVar2.n(l2, jSONObject.toString());
                    iodVar2.j.a(l2, o2);
                    break;
                } else {
                    ei6.j("MediaInfo and MediaQueueData should not be both null");
                    break;
                }
            default:
                iod iodVar3 = ri9Var.c;
                pod o3 = o();
                iodVar3.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l3 = iodVar3.l();
                long j2 = ((s27) obj).a;
                try {
                    jSONObject4.put("requestId", l3);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "SEEK");
                    jSONObject4.put("mediaSessionId", iodVar3.p());
                    Pattern pattern2 = ef1.a;
                    jSONObject4.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                iodVar3.n(l3, jSONObject4.toString());
                iodVar3.g = Long.valueOf(j2);
                iodVar3.m.a(l3, new bza(iodVar3, o3, z ? 1 : 0, (byte) 14));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yod(ri9 ri9Var, Object obj, byte b) {
        super(ri9Var, false);
        this.r = b;
        this.s = ri9Var;
        this.t = obj;
    }
}
