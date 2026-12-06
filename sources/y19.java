// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y19 extends be9 {
    public final Context c;
    public final /* synthetic */ a29 d;

    public y19(a29 a29Var, Context context) {
        this.d = a29Var;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int b = ef9Var.b();
        a29 a29Var = this.d;
        if (b == a29Var.G) {
            return a29Var.r;
        }
        if (ef9Var.b() == a29Var.Y) {
            return true;
        }
        switch (ef9Var.f) {
        }
        return a29Var.r;
    }

    @Override // ie9
    public final int b() {
        return this.d.a0;
    }

    @Override // ie9
    public final int d(int i) {
        a29 a29Var = this.d;
        if (i == a29Var.x || i == a29Var.M || i == a29Var.V || i == a29Var.R) {
            return 0;
        }
        if (i == a29Var.H || i == a29Var.I || i == a29Var.K || i == a29Var.J || i == a29Var.S || i == a29Var.T || i == a29Var.Y) {
            return 1;
        }
        if (i == a29Var.P || i == a29Var.X || i == a29Var.L || i == a29Var.U) {
            return 2;
        }
        if (i == a29Var.W) {
            return 3;
        }
        if (i == a29Var.N || i == a29Var.O) {
            return 4;
        }
        if (i == a29Var.y) {
            return 5;
        }
        if (i == a29Var.E || i == a29Var.Z) {
            return 6;
        }
        return (i == a29Var.F || i == a29Var.G || i == a29Var.Q) ? 7 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        a29 a29Var = this.d;
        nvb nvbVar = a29Var.e;
        long j = a29Var.h;
        long j2 = a29Var.f;
        int i8 = ef9Var.f;
        View view = ef9Var.a;
        switch (i8) {
            case 0:
                vj5 vj5Var = (vj5) view;
                if (i != a29Var.x) {
                    if (i != a29Var.M) {
                        if (i != a29Var.V) {
                            if (i == a29Var.R) {
                                vj5Var.setText(fg6.M0(2131742873, null));
                                break;
                            }
                        } else {
                            vj5Var.setText(fg6.M0(2131747579, null));
                            break;
                        }
                    } else {
                        vj5Var.setText(fg6.M0(2131746314, null));
                        break;
                    }
                } else {
                    vj5Var.setText(fg6.M0(2131750428, null));
                    break;
                }
                break;
            case 1:
                iub iubVar = (iub) view;
                String p = xv7.p(j2, j, false);
                i2 = ((e) a29Var).currentAccount;
                SharedPreferences sharedPreferences = qh7.s1(i2).Z3;
                if (i != a29Var.Y) {
                    qwb.X(iubVar.getTextView(), svb.G6, nvbVar);
                    if (i != a29Var.H) {
                        if (i != a29Var.S) {
                            if (i != a29Var.I) {
                                if (i != a29Var.K) {
                                    if (i != a29Var.J) {
                                        if (i == a29Var.T) {
                                            int g = ez6.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            iubVar.c(fg6.M0(2131743211, null), fg6.M0(2131748467, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        iubVar.c(fg6.M0(2131743211, null), fg6.M0(2131743209, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    iubVar.c(fg6.M0(2131743211, null), fg6.M0(2131745039, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                iubVar.c(fg6.M0(2131743211, null), fg6.M0(2131743210, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = ez6.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = ez6.g("smart_delay_", p, sharedPreferences, yt7.J2);
                                        if (g2 != 0) {
                                            iubVar.c(fg6.M0(2131744973, null), fg6.a0("SmartNotificationsInfo", null, 2131744971, Integer.valueOf(g2), fg6.G(g3 / 60, "Minutes", new Object[0])), false, a29Var.K != -1);
                                            break;
                                        } else {
                                            iubVar.c(fg6.M0(2131744973, null), fg6.M0(2131744972, null), false, a29Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = ez6.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        iubVar.c(fg6.M0(2131747581, null), fg6.M0(2131747556, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    iubVar.c(fg6.M0(2131747581, null), fg6.M0(2131747557, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                iubVar.c(fg6.M0(2131747581, null), fg6.M0(2131747555, null), false, false);
                                                break;
                                            }
                                        } else {
                                            iubVar.c(fg6.M0(2131747581, null), fg6.M0(2131747554, null), false, false);
                                            break;
                                        }
                                    } else {
                                        iubVar.c(fg6.M0(2131747581, null), fg6.M0(2131747558, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = ez6.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = fg6.M0(2131743211, null);
                                                String M03 = fg6.M0(2131748467, null);
                                                if (a29Var.J == -1 && a29Var.K == -1) {
                                                    r11 = false;
                                                }
                                                iubVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = fg6.M0(2131743211, null);
                                            String M05 = fg6.M0(2131743209, null);
                                            if (a29Var.J == -1 && a29Var.K == -1) {
                                                r11 = false;
                                            }
                                            iubVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = fg6.M0(2131743211, null);
                                        String M07 = fg6.M0(2131745039, null);
                                        if (a29Var.J == -1 && a29Var.K == -1) {
                                            r11 = false;
                                        }
                                        iubVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = fg6.M0(2131743211, null);
                                    String M09 = fg6.M0(2131743210, null);
                                    if (a29Var.J == -1 && a29Var.K == -1) {
                                        r11 = false;
                                    }
                                    iubVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(f10.i("ringtone_", p), fg6.M0(2131751557, null));
                            if (string.equals("NoSound")) {
                                string = fg6.M0(2131747830, null);
                            }
                            iubVar.c(fg6.M0(2131742835, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(f10.i("sound_", p), fg6.M0(2131744953, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = a29Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? fg6.M0(2131751637, null) : pw7.g0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = fg6.M0(2131747830, null);
                        } else if (string2.equals("Default")) {
                            string2 = fg6.M0(2131744953, null);
                        }
                        iubVar.c(fg6.M0(2131744956, null), string2, false, true);
                        break;
                    }
                } else {
                    iubVar.b(fg6.M0(2131745776, null), false);
                    qwb.X(iubVar.getTextView(), svb.q7, nvbVar);
                    break;
                }
                break;
            case 2:
                atb atbVar = (atb) view;
                atbVar.setFixedSize(0);
                if (i != a29Var.P) {
                    if (i != a29Var.X) {
                        if (i != a29Var.L) {
                            if (i == a29Var.U) {
                                atbVar.setText(fg6.M0(2131742838, null));
                                break;
                            }
                        } else if (a29Var.K != -1) {
                            atbVar.setText(fg6.M0(2131746546, null));
                            break;
                        } else {
                            atbVar.setText("");
                            break;
                        }
                    } else {
                        atbVar.setText(fg6.M0(2131747577, null));
                        break;
                    }
                } else {
                    atbVar.setText(fg6.M0(2131746313, null));
                    break;
                }
                break;
            case 3:
                qsb qsbVar = (qsb) view;
                String p2 = xv7.p(j2, j, false);
                i3 = ((e) a29Var).currentAccount;
                SharedPreferences sharedPreferences2 = qh7.s1(i3).Z3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? ez6.g("color_", p2, sharedPreferences2, -16776961) : ai3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (qsb.f[i9] == g6) {
                            g6 = qsb.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                qsbVar.b(g6, fg6.M0(2131747578, null), false);
                break;
            case 4:
                k99 k99Var = (k99) view;
                i4 = ((e) a29Var).currentAccount;
                SharedPreferences sharedPreferences3 = qh7.s1(i4).Z3;
                int g7 = ez6.g("popup_", xv7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(ai3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != a29Var.N) {
                    if (i == a29Var.O) {
                        k99Var.c(fg6.M0(2131746775, null), g7 == 2, false);
                        k99Var.setTag(2);
                        break;
                    }
                } else {
                    k99Var.c(fg6.M0(2131746774, null), g7 == 1, true);
                    k99Var.setTag(1);
                    break;
                }
                break;
            case 5:
                qic qicVar = (qic) view;
                if (ai3.D(j2)) {
                    i6 = ((e) a29Var).currentAccount;
                    M0 = qh7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) a29Var).currentAccount;
                    M0 = qh7.s1(i5).M0(Long.valueOf(-j2));
                }
                qicVar.a(null, M0);
                break;
            case 6:
                xja xjaVar = (xja) view;
                boolean z = i > 0;
                r11 = i < a29Var.a0 - 1;
                if (xjaVar.c != z || xjaVar.d != r11) {
                    xjaVar.c = z;
                    xjaVar.d = r11;
                    int i10 = xjaVar.b;
                    if (i10 != 0) {
                        xjaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        xjaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                osb osbVar = (osb) view;
                i7 = ((e) a29Var).currentAccount;
                SharedPreferences sharedPreferences4 = qh7.s1(i7).Z3;
                if (i != a29Var.F) {
                    if (i != a29Var.G) {
                        if (i == a29Var.Q) {
                            String i11 = f10.i("stories_", xv7.p(j2, j, false));
                            if (a29Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            osbVar.f(fg6.M0(2131744343, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = xv7.p(j2, j, false);
                        osbVar.f(fg6.M0(2131748281, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    osbVar.f(fg6.M0(2131747599, null), a29Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View vj5Var;
        nvb nvbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                vj5Var = new vj5(context, nvbVar);
                qwb.h(svb.d6, nvbVar, vj5Var);
                break;
            case 1:
                vj5Var = new iub(0, nvbVar, context);
                qwb.h(svb.d6, nvbVar, vj5Var);
                break;
            case 2:
                vj5Var = new atb(context, nvbVar);
                break;
            case 3:
                vj5Var = new qsb(context, nvbVar);
                qwb.h(svb.d6, nvbVar, vj5Var);
                break;
            case 4:
                vj5Var = new k99(context, nvbVar);
                qwb.h(svb.d6, nvbVar, vj5Var);
                break;
            case 5:
                vj5Var = new qic(context, nvbVar);
                qwb.h(svb.d6, nvbVar, vj5Var);
                break;
            case 6:
                vj5Var = new xja(context, (to9) null);
                break;
            default:
                vj5Var = new osb(context, nvbVar);
                qwb.h(svb.d6, nvbVar, vj5Var);
                break;
        }
        return ez6.h(vj5Var, vj5Var, -1, -2);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        int i = ef9Var.f;
        View view = ef9Var.a;
        a29 a29Var = this.d;
        if (i == 0) {
            ((vj5) view).a(null, a29Var.r);
            return;
        }
        if (i == 1) {
            iub iubVar = (iub) view;
            if (ef9Var.b() == a29Var.Y) {
                iubVar.a(null, true);
                return;
            } else {
                iubVar.a(null, a29Var.r);
                return;
            }
        }
        if (i == 2) {
            ((atb) view).c(null, a29Var.r);
            return;
        }
        if (i == 3) {
            ((qsb) view).a(null, a29Var.r);
            return;
        }
        if (i == 4) {
            ((k99) view).b(null, a29Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        osb osbVar = (osb) view;
        if (ef9Var.b() == a29Var.G) {
            osbVar.e(null, a29Var.r);
        } else if (ef9Var.b() == a29Var.Q) {
            osbVar.e(null, a29Var.r);
        } else {
            osbVar.e(null, true);
        }
    }
}
