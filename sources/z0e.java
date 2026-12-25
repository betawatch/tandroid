// default package

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class z0e extends w4e {
    public final /* synthetic */ byte r;
    public final /* synthetic */ lq9 s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0e(lq9 lq9Var, int[] iArr) {
        super(lq9Var, true);
        this.r = (byte) 0;
        this.s = lq9Var;
        this.t = iArr;
    }

    @Override // w4e
    public final void n() {
        JSONObject jSONObject;
        byte b = this.r;
        Object obj = this.t;
        lq9 lq9Var = this.s;
        boolean z = false;
        switch (b) {
            case 0:
                j0e j0eVar = lq9Var.c;
                q0e o = o();
                int[] iArr = (int[]) obj;
                j0eVar.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l = j0eVar.l();
                try {
                    jSONObject2.put("requestId", l);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEMS");
                    jSONObject2.put("mediaSessionId", j0eVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject2.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                j0eVar.n(l, jSONObject2.toString());
                j0eVar.s.a(l, o);
                break;
            case 1:
                j0e j0eVar2 = lq9Var.c;
                q0e o2 = o();
                i67 i67Var = (i67) obj;
                j0eVar2.getClass();
                MediaInfo mediaInfo = i67Var.a;
                z67 z67Var = i67Var.b;
                if (mediaInfo != null || z67Var != null) {
                    long[] jArr = i67Var.f;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        MediaInfo mediaInfo2 = i67Var.a;
                        if (mediaInfo2 != null) {
                            jSONObject3.put("media", mediaInfo2.b());
                        }
                        if (z67Var != null) {
                            jSONObject3.put("queueData", z67Var.b());
                        }
                        jSONObject3.putOpt("autoplay", i67Var.c);
                        long j = i67Var.d;
                        if (j != -1) {
                            Pattern pattern = tg1.a;
                            jSONObject3.put("currentTime", j / 1000.0d);
                        }
                        jSONObject3.put("playbackRate", i67Var.e);
                        jSONObject3.putOpt("credentials", i67Var.r);
                        jSONObject3.putOpt("credentialsType", i67Var.s);
                        jSONObject3.putOpt("atvCredentials", i67Var.w);
                        jSONObject3.putOpt("atvCredentialsType", i67Var.x);
                        if (jArr != null) {
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i2 = 0; i2 < jArr.length; i2++) {
                                jSONArray2.put(i2, jArr[i2]);
                            }
                            jSONObject3.put("activeTrackIds", jSONArray2);
                        }
                        jSONObject3.putOpt("customData", i67Var.n);
                        jSONObject3.put("requestId", i67Var.y);
                        jSONObject = jSONObject3;
                    } catch (JSONException e) {
                        pr6 pr6Var = i67.H;
                        Log.e(pr6Var.a, pr6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                        jSONObject = new JSONObject();
                    }
                    long l2 = j0eVar2.l();
                    try {
                        jSONObject.put("requestId", l2);
                        jSONObject.put(TeXSymbolParser.TYPE_ATTR, "LOAD");
                    } catch (JSONException unused2) {
                    }
                    j0eVar2.n(l2, jSONObject.toString());
                    j0eVar2.j.a(l2, o2);
                    break;
                } else {
                    to6.k("MediaInfo and MediaQueueData should not be both null");
                    break;
                }
            default:
                j0e j0eVar3 = lq9Var.c;
                q0e o3 = o();
                j0eVar3.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l3 = j0eVar3.l();
                long j2 = ((n97) obj).a;
                try {
                    jSONObject4.put("requestId", l3);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "SEEK");
                    jSONObject4.put("mediaSessionId", j0eVar3.p());
                    Pattern pattern2 = tg1.a;
                    jSONObject4.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                j0eVar3.n(l3, jSONObject4.toString());
                j0eVar3.g = Long.valueOf(j2);
                j0eVar3.m.a(l3, new t7b(j0eVar3, o3, z ? 1 : 0, (byte) 15));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z0e(lq9 lq9Var, Object obj, byte b) {
        super(lq9Var, false);
        this.r = b;
        this.s = lq9Var;
        this.t = obj;
    }
}
