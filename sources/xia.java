// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xia extends gf9 {
    public final Context c;
    public final /* synthetic */ SessionsActivity d;

    public xia(SessionsActivity sessionsActivity, Context context) {
        this.d = sessionsActivity;
        this.c = context;
        C(true);
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i;
        int i2;
        int b = ig9Var.b();
        SessionsActivity sessionsActivity = this.d;
        i = sessionsActivity.terminateAllSessionsRow;
        if (b == i) {
            return true;
        }
        if (b >= sessionsActivity.K && b < sessionsActivity.L) {
            return true;
        }
        if (b >= sessionsActivity.M && b < sessionsActivity.N) {
            return true;
        }
        if ((b >= sessionsActivity.G && b < sessionsActivity.H) || b == sessionsActivity.y) {
            return true;
        }
        i2 = sessionsActivity.ttlRow;
        return b == i2;
    }

    @Override // mf9
    public final int b() {
        return this.d.S;
    }

    @Override // mf9
    public final long c(int i) {
        int i2;
        int i3;
        int hash;
        SessionsActivity sessionsActivity = this.d;
        i2 = sessionsActivity.terminateAllSessionsRow;
        if (i == i2) {
            hash = Objects.hash(0, 0);
        } else if (i == sessionsActivity.E) {
            hash = Objects.hash(0, 1);
        } else if (i == sessionsActivity.O) {
            hash = Objects.hash(0, 2);
        } else if (i == sessionsActivity.I) {
            hash = Objects.hash(0, 3);
        } else if (i == sessionsActivity.R) {
            hash = Objects.hash(0, 4);
        } else if (i == sessionsActivity.U) {
            hash = Objects.hash(0, 5);
        } else if (i == sessionsActivity.P) {
            hash = Objects.hash(0, 6);
        } else if (i == sessionsActivity.x) {
            hash = Objects.hash(0, 7);
        } else if (i == sessionsActivity.J) {
            hash = Objects.hash(0, 8);
        } else if (i == sessionsActivity.F) {
            hash = Objects.hash(0, 9);
        } else if (i == sessionsActivity.T) {
            hash = Objects.hash(0, 10);
        } else if (i == sessionsActivity.y) {
            hash = Objects.hash(0, 11);
        } else {
            int i4 = sessionsActivity.K;
            if (i < i4 || i >= sessionsActivity.L) {
                int i5 = sessionsActivity.M;
                if (i < i5 || i >= sessionsActivity.N) {
                    int i6 = sessionsActivity.G;
                    if (i >= i6 && i < sessionsActivity.H) {
                        TLObject tLObject = (TLObject) sessionsActivity.e.get(i - i6);
                        if (tLObject instanceof TLRPC.TL_authorization) {
                            hash = Objects.hash(2, Long.valueOf(((TLRPC.TL_authorization) tLObject).hash));
                        } else {
                            if (tLObject instanceof TLRPC.TL_webAuthorization) {
                                hash = Objects.hash(2, Long.valueOf(((TLRPC.TL_webAuthorization) tLObject).hash));
                            }
                            hash = Objects.hash(0, -1);
                        }
                    } else if (i == sessionsActivity.Q) {
                        hash = Objects.hash(0, 12);
                    } else {
                        i3 = sessionsActivity.ttlRow;
                        if (i == i3) {
                            hash = Objects.hash(0, 13);
                        }
                        hash = Objects.hash(0, -1);
                    }
                } else {
                    hash = Objects.hash(3, Long.valueOf(((TL_account.TL_connectedBot) sessionsActivity.f.get(i - i5)).bot_id));
                }
            } else {
                TLObject tLObject2 = (TLObject) sessionsActivity.d.get(i - i4);
                if (tLObject2 instanceof TLRPC.TL_authorization) {
                    hash = Objects.hash(1, Long.valueOf(((TLRPC.TL_authorization) tLObject2).hash));
                } else {
                    if (tLObject2 instanceof TLRPC.TL_webAuthorization) {
                        hash = Objects.hash(1, Long.valueOf(((TLRPC.TL_webAuthorization) tLObject2).hash));
                    }
                    hash = Objects.hash(0, -1);
                }
            }
        }
        return hash;
    }

    @Override // mf9
    public final int d(int i) {
        int i2;
        int i3;
        SessionsActivity sessionsActivity = this.d;
        i2 = sessionsActivity.terminateAllSessionsRow;
        if (i == i2) {
            return 0;
        }
        if (i == sessionsActivity.E || i == sessionsActivity.O || i == sessionsActivity.I || i == sessionsActivity.R || i == sessionsActivity.U || i == sessionsActivity.P) {
            return 1;
        }
        if (i == sessionsActivity.x || i == sessionsActivity.J || i == sessionsActivity.F || i == sessionsActivity.T) {
            return 2;
        }
        if (i == sessionsActivity.y) {
            return 4;
        }
        if (i >= sessionsActivity.K && i < sessionsActivity.L) {
            return 4;
        }
        if (i >= sessionsActivity.M && i < sessionsActivity.N) {
            return 4;
        }
        if (i >= sessionsActivity.G && i < sessionsActivity.H) {
            return 4;
        }
        if (i == sessionsActivity.Q) {
            return 5;
        }
        i3 = sessionsActivity.ttlRow;
        return i == i3 ? 6 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2;
        int i3 = ig9Var.f;
        if (i3 == 0) {
            gtb gtbVar = (gtb) ig9Var.a;
            i2 = this.d.terminateAllSessionsRow;
            if (i != i2) {
                if (i == this.d.Q) {
                    int i4 = nwb.q6;
                    gtbVar.g(i4, i4);
                    gtbVar.setTag(Integer.valueOf(i4));
                    gtbVar.o(R.drawable.msg_qrcode, kh6.M0(2131753879, null), !this.d.d.isEmpty());
                    return;
                }
                return;
            }
            int i5 = nwb.p7;
            gtbVar.g(i5, i5);
            gtbVar.setTag(Integer.valueOf(i5));
            if (this.d.w) {
                gtbVar.o(R.drawable.msg_block2, kh6.M0(2131743793, null), false);
                return;
            } else {
                gtbVar.o(R.drawable.msg_block2, kh6.M0(2131743794, null), false);
                return;
            }
        }
        if (i3 == 1) {
            wtb wtbVar = (wtb) ig9Var.a;
            wtbVar.setFixedSize(0);
            SessionsActivity sessionsActivity = this.d;
            if (i == sessionsActivity.E) {
                if (sessionsActivity.w) {
                    wtbVar.setText(kh6.M0(2131752031, null));
                    return;
                } else {
                    wtbVar.setText(kh6.M0(2131752032, null));
                    return;
                }
            }
            if (i == sessionsActivity.O) {
                if (sessionsActivity.w) {
                    wtbVar.setText(kh6.M0(2131743789, null));
                    return;
                } else if (sessionsActivity.d.isEmpty()) {
                    wtbVar.setText("");
                    return;
                } else {
                    wtbVar.setText(kh6.M0(2131745218, null));
                    return;
                }
            }
            if (i == sessionsActivity.I) {
                wtbVar.setText(kh6.M0(2131748473, null));
                return;
            } else {
                if (i == sessionsActivity.R || i == sessionsActivity.U || i == sessionsActivity.P) {
                    wtbVar.setText("");
                    wtbVar.setFixedSize(12);
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            zk5 zk5Var = (zk5) ig9Var.a;
            SessionsActivity sessionsActivity2 = this.d;
            if (i == sessionsActivity2.x) {
                zk5Var.setText(kh6.M0(2131751651, null));
                return;
            }
            if (i == sessionsActivity2.J) {
                if (sessionsActivity2.w) {
                    zk5Var.setText(kh6.M0(2131747429, null));
                    return;
                } else {
                    zk5Var.setText(kh6.M0(2131747432, null));
                    return;
                }
            }
            if (i == sessionsActivity2.F) {
                zk5Var.setText(kh6.M0(2131748474, null));
                return;
            } else {
                if (i == sessionsActivity2.T) {
                    zk5Var.setText(kh6.M0(2131743792, null));
                    return;
                }
                return;
            }
        }
        if (i3 != 5) {
            View view = ig9Var.a;
            if (i3 == 6) {
                evb evbVar = (evb) view;
                int i6 = this.d.s;
                evbVar.c(kh6.M0(2131749010, null), (i6 <= 30 || i6 > 183) ? i6 == 365 ? kh6.G(i6 / 365, "Years", new Object[0]) : kh6.G(i6 / 7, "Weeks", new Object[0]) : kh6.G(i6 / 30, "Months", new Object[0]), true, false);
                return;
            }
            gha ghaVar = (gha) view;
            SessionsActivity sessionsActivity3 = this.d;
            if (i != sessionsActivity3.y) {
                int i7 = sessionsActivity3.K;
                if (i >= i7 && i < sessionsActivity3.L) {
                    ghaVar.c((TLObject) sessionsActivity3.d.get(i - i7), i != this.d.L - 1);
                    return;
                }
                int i8 = sessionsActivity3.M;
                if (i < i8 || i >= sessionsActivity3.N) {
                    int i9 = sessionsActivity3.G;
                    if (i < i9 || i >= sessionsActivity3.H) {
                        return;
                    }
                    ghaVar.c((TLObject) sessionsActivity3.e.get(i - i9), i != this.d.H - 1);
                    return;
                }
                int i10 = i - i8;
                ArrayList arrayList = sessionsActivity3.f;
                if (arrayList == null || i10 < 0 || i10 >= arrayList.size()) {
                    return;
                }
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.d.f.get(i10);
                SessionsActivity sessionsActivity4 = this.d;
                if (i != sessionsActivity4.N - 1 && i != sessionsActivity4.L - 1) {
                    r1 = true;
                }
                ghaVar.c(tL_connectedBot, r1);
                return;
            }
            TLRPC.TL_authorization tL_authorization = sessionsActivity3.h;
            if (tL_authorization == null) {
                tL_authorization = new TLRPC.TL_authorization();
                tL_authorization.flags = 1;
                tL_authorization.current = true;
                tL_authorization.platform = "Android";
                tL_authorization.device_model = Build.MANUFACTURER + " " + Build.MODEL;
                StringBuilder sb = new StringBuilder("SDK ");
                sb.append(Build.VERSION.SDK_INT);
                tL_authorization.system_version = sb.toString();
                tL_authorization.app_name = "Telegram Android";
                tL_authorization.app_version = "";
                try {
                    PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                    tL_authorization.app_version = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                    boolean z = o21.a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(tL_authorization.app_version);
                    sb2.append(" beta");
                    tL_authorization.app_version = sb2.toString();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                tL_authorization.country = "";
                tL_authorization.region = "";
                tL_authorization.ip = "";
            }
            ghaVar.c(tL_authorization, (this.d.d.isEmpty() && this.d.e.isEmpty() && this.d.Q == -1) ? false : true);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            frameLayout = new gtb(context);
        } else if (i == 1) {
            frameLayout = new wtb(context);
        } else if (i != 2) {
            SessionsActivity sessionsActivity = this.d;
            if (i == 5) {
                frameLayout = new yia(sessionsActivity, context);
            } else if (i != 6) {
                boolean z = sessionsActivity.w;
                gha ghaVar = new gha(context);
                ghaVar.s = new gn(ghaVar);
                ghaVar.x = njc.t0;
                LinearLayout linearLayout = new LinearLayout(context);
                ghaVar.w = linearLayout;
                linearLayout.setOrientation(0);
                linearLayout.setWeightSum(1.0f);
                ghaVar.a = z;
                int i2 = 21;
                if (z) {
                    boolean z2 = kh6.a0;
                    ghaVar.addView(linearLayout, k1f.d(-1, 30.0f, (z2 ? 5 : 3) | 48, z2 ? 15 : 49, 11.0f, z2 ? 49 : 15, 0.0f));
                    zc0 zc0Var = new zc0((iwb) null);
                    ghaVar.n = zc0Var;
                    zc0Var.s(bm.M(10.0f));
                    lf0 lf0Var = new lf0(context);
                    ghaVar.h = lf0Var;
                    lf0Var.setRoundRadius(bm.M(10.0f));
                    boolean z3 = kh6.a0;
                    ghaVar.addView(lf0Var, k1f.d(20, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 21, 13.0f, z3 ? 21 : 0, 0.0f));
                } else {
                    lf0 lf0Var2 = new lf0(context);
                    ghaVar.f = lf0Var2;
                    lf0Var2.setRoundRadius(bm.M(10.0f));
                    boolean z4 = kh6.a0;
                    ghaVar.addView(lf0Var2, k1f.d(42, 42.0f, (z4 ? 5 : 3) | 48, z4 ? 0 : 16, 9.0f, z4 ? 16 : 0, 0.0f));
                    ghaVar.n = new zc0((iwb) null);
                    lf0 lf0Var3 = new lf0(context);
                    ghaVar.h = lf0Var3;
                    lf0Var3.setRoundRadius(bm.M(10.0f));
                    boolean z5 = kh6.a0;
                    ghaVar.addView(lf0Var3, k1f.d(42, 42.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 16, 9.0f, z5 ? 16 : 0, 0.0f));
                    boolean z6 = kh6.a0;
                    ghaVar.addView(linearLayout, k1f.d(-1, 30.0f, (z6 ? 5 : 3) | 48, z6 ? 15 : 72, 6.333f, z6 ? 72 : 15, 0.0f));
                }
                TextView textView = new TextView(context);
                ghaVar.b = textView;
                int i3 = nwb.G6;
                lxb.X(textView, i3, null);
                textView.setTextSize(1, !z ? 15.0f : 16.0f);
                textView.setLines(1);
                textView.setTypeface(bm.o());
                textView.setMaxLines(1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity((kh6.a0 ? 5 : 3) | 48);
                TextView textView2 = new TextView(context);
                ghaVar.c = textView2;
                textView2.setTextSize(1, !z ? 12.0f : 13.0f);
                textView2.setGravity((kh6.a0 ? 3 : 5) | 48);
                if (kh6.a0) {
                    linearLayout.addView(textView2, k1f.t(-2, -1, 51, 0, 2, 0, 0));
                    linearLayout.addView(textView, k1f.q(0, -1, 1.0f, 53, 10, 0, 0, 0));
                } else {
                    linearLayout.addView(textView, k1f.q(0, -1, 1.0f, 51, 0, 0, 10, 0));
                    linearLayout.addView(textView2, k1f.t(-2, -1, 53, 0, 2, 0, 0));
                }
                if (!kh6.a0) {
                    i2 = z ? 21 : 72;
                    r7 = 21;
                } else if (z) {
                    r7 = 21;
                }
                TextView textView3 = new TextView(context);
                ghaVar.d = textView3;
                lxb.X(textView3, i3, null);
                js8.w(textView3, 1, !z ? 13.0f : 14.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setEllipsize(truncateAt);
                textView3.setGravity((kh6.a0 ? 5 : 3) | 48);
                float f = i2;
                float f2 = r7;
                ghaVar.addView(textView3, k1f.d(-1, -2.0f, (kh6.a0 ? 5 : 3) | 48, f, !z ? 28.0f : 36.0f, f2, 0.0f));
                TextView textView4 = new TextView(context);
                ghaVar.e = textView4;
                lxb.X(textView4, nwb.A6, null);
                js8.w(textView4, 1, z ? 14.0f : 13.0f, 1, 1);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setGravity((kh6.a0 ? 5 : 3) | 48);
                ghaVar.addView(textView4, k1f.d(-1, -2.0f, (kh6.a0 ? 5 : 3) | 48, f, !z ? 46.0f : 59.0f, f2, 0.0f));
                frameLayout = ghaVar;
            } else {
                frameLayout = new evb(context);
            }
        } else {
            frameLayout = new zk5(context);
        }
        return new re9(frameLayout);
    }
}
